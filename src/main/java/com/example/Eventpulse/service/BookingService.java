package com.example.Eventpulse.service;

import com.example.Eventpulse.dto.BookingRequest;
import com.example.Eventpulse.dto.BookingResponse;
import java.util.List;

public interface BookingService {
    BookingResponse createBooking(BookingRequest request);
    List<BookingResponse> getAllBookings();
    BookingResponse getBookingById(String id);
    BookingResponse cancelBooking(String bookingId);
    List<BookingResponse> getBookingsByUserId(String userId);
}