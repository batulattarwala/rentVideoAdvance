package com.example.RentVideoAdvance.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RentVideoAdvance.Entity.*;
import com.example.RentVideoAdvance.Repository.*;;
@Service
public class RentalService {
    @Autowired private RentalRepository rentalRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private VideoRepository videoRepo;

    public void rentVideo(Long videoId, String email) {
        User user = userRepo.findByEmail(email).orElseThrow();
        if (rentalRepo.countByUserAndReturnedFalse(user) >= 2)
            throw new RuntimeException("Only 2 active rentals allowed");

        Video video = videoRepo.findById(videoId).orElseThrow();
        if (!video.isAvailable()) throw new RuntimeException("Video not available");

        Rental rental = new Rental();
        rental.setUser(user);
        rental.setVideo(video);
        rentalRepo.save(rental);

        video.setAvailable(false);
        videoRepo.save(video);
    }

    public void returnVideo(Long videoId, String email) {
        User user = userRepo.findByEmail(email).orElseThrow();
        Video video = videoRepo.findById(videoId).orElseThrow();

        Rental rental = rentalRepo.findByUserAndVideoAndReturnedFalse(user, video)
            .orElseThrow(() -> new RuntimeException("Rental not found"));

        rental.setReturned(true);
        rentalRepo.save(rental);

        video.setAvailable(true);
        videoRepo.save(video);
    }
}

