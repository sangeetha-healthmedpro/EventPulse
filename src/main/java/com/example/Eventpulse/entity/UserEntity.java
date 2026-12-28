package com.example.Eventpulse.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data // Generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor // Generates a no-argument constructor
@AllArgsConstructor // Generates a constructor with all fields
@Document(collection = "Users") // Tells MongoDB this class maps to the "users" collection
public class UserEntity {

    @Id // Marks this field as the primary key in MongoDB
    private String id;

    private String name;
    private String email;
    private String role; // e.g., "CUSTOMER" or "ORGANIZER"
}