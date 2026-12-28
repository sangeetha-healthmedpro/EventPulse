package com.example.Eventpulse.service.impl;

import com.example.Eventpulse.dto.BookingRequest;
import com.example.Eventpulse.dto.BookingResponse;
import com.example.Eventpulse.entity.BookingEntity;
import com.example.Eventpulse.entity.TicketTierEntity;
import com.example.Eventpulse.exception.ResourceNotFoundException;
import com.example.Eventpulse.repository.BookingRepository;
import com.example.Eventpulse.repository.TicketTierRepository;
import com.example.Eventpulse.repository.UserRepository;
import com.example.Eventpulse.repository.EventRepository;
import com.example.Eventpulse.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TicketTierRepository ticketTierRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private MongoTemplate mongoTemplate; // For atomic operations

    @Override
    public BookingResponse createBooking(BookingRequest request) {
        // 1. Validate user exists
        if (!userRepository.existsById(request.getUserId())) {
            throw new ResourceNotFoundException("User not found with id: " + request.getUserId());
        }

        // 2. Get ticket tier and validate event exists & is active
        TicketTierEntity tier = ticketTierRepository.findById(request.getTicketTierId())
                .orElseThrow(() -> new ResourceNotFoundException("Ticket tier not found with id: " + request.getTicketTierId()));

        if (!eventRepository.existsById(tier.getEventId())) {
            throw new ResourceNotFoundException("Event not found for this ticket tier");
        }

        // Check event status (we need to fetch full event to check status)
        var event = eventRepository.findById(tier.getEventId()).orElse(null);
        if (event != null && "CANCELLED".equals(event.getStatus())) {
            throw new IllegalStateException("Cannot book tickets for a cancelled event");
        }

        // 3. Validate quantity
        if (request.getQuantity() <= 0) {
            throw new IllegalArgumentException("Booking quantity must be greater than zero");
        }

        // 4. ATOMIC STOCK UPDATE - Prevents double booking of last ticket
        Query query = new Query(Criteria.where("_id").is(request.getTicketTierId())
                .and("availableQuantity").gte(request.getQuantity()));
        Update update = new Update().inc("availableQuantity", -request.getQuantity());

        TicketTierEntity updatedTier = mongoTemplate.findAndModify(query, update, TicketTierEntity.class);

        if (updatedTier == null) {
            throw new IllegalStateException("Insufficient tickets available. Requested: "
                    + request.getQuantity() + ", Available: less than requested");
        }

        // 5. Calculate total amount
        BigDecimal totalAmount = tier.getPrice().multiply(BigDecimal.valueOf(request.getQuantity()));

        // 6. Create booking
        BookingEntity booking = new BookingEntity();
        booking.setUserId(request.getUserId());
        booking.setEventId(tier.getEventId());
        booking.setTicketTierId(request.getTicketTierId());
        booking.setQuantity(request.getQuantity());
        booking.setTotalAmount(totalAmount);
        booking.setStatus("BOOKED");

        BookingEntity saved = bookingRepository.save(booking);
        return mapToResponse(saved);
    }

    @Override
    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public BookingResponse getBookingById(String id) {
        BookingEntity booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
        return mapToResponse(booking);
    }

    @Override
    public BookingResponse cancelBooking(String bookingId) {
        BookingEntity booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));

        // Prevent double cancellation
        if ("CANCELLED".equals(booking.getStatus())) {
            throw new IllegalStateException("Booking is already cancelled");
        }

        // Restore ticket stock atomically
        Query query = new Query(Criteria.where("_id").is(booking.getTicketTierId()));
        Update update = new Update().inc("availableQuantity", booking.getQuantity());
        mongoTemplate.updateFirst(query, update, TicketTierEntity.class);

        // Update booking status
        booking.setStatus("CANCELLED");
        BookingEntity updated = bookingRepository.save(booking);
        return mapToResponse(updated);
    }

    @Override
    public List<BookingResponse> getBookingsByUserId(String userId) {

        // Validate user exists
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }

        System.out.println("Searching bookings for userId: " + userId);

        List<BookingEntity> bookings = bookingRepository.findByUserId(userId);

        System.out.println("Bookings found: " + bookings.size());

        return bookings.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private BookingResponse mapToResponse(BookingEntity entity) {
        return new BookingResponse(
                entity.getId(),
                entity.getUserId(),
                entity.getEventId(),
                entity.getTicketTierId(),
                entity.getQuantity(),
                entity.getTotalAmount(),
                entity.getStatus()
        );
    }
}