package com.example.RentVideoAdvance.Entity;

import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
public class Video {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String director;
    private String genre;
    private boolean available = true;

    // Getters and Setters
}

