package com.example.Eventpulse.repository;
import com.example.Eventpulse.entity.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository // Marks this as a Spring Bean for database operations
public interface UserRepository extends MongoRepository<UserEntity, String> {
    // Spring Data MongoDB automatically provides methods like save(), findById(), findAll(), delete()
}