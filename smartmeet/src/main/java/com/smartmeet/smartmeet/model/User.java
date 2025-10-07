package com.smartmeet.smartmeet.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    @ElementCollection
    private List<String> availableSlots; // Example: ["2025-10-07T10:00", "2025-10-07T11:00"]

    // Constructors
    public User() {}

    public User(String name, String email, List<String> availableSlots) {
        this.name = name;
        this.email = email;
        this.availableSlots = availableSlots;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<String> getAvailableSlots() { return availableSlots; }
    public void setAvailableSlots(List<String> availableSlots) { this.availableSlots = availableSlots; }
}
