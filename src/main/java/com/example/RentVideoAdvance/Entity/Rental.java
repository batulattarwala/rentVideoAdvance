package com.example.RentVideoAdvance.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
@Data
@Entity
public class Rental {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    private Video video;

    private LocalDateTime rentedAt = LocalDateTime.now();
    private boolean returned = false;

    // Getters and Setters
}

