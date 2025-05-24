package com.example.RentVideoAdvance.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RentVideoAdvance.Entity.*;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    int countByUserAndReturnedFalse(User user);
    Optional<Rental> findByUserAndVideoAndReturnedFalse(User user, Video video);
}

