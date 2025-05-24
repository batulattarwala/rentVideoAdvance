package com.example.RentVideoAdvance.Controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.example.RentVideoAdvance.Services.*;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {
    @Autowired private RentalService rentalService;

    @PostMapping("/{id}/rent")
    @PreAuthorize("hasAuthority(CUSTOMER)")
    public void rentVideo(@PathVariable Long id, Authentication auth) {
        rentalService.rentVideo(id, auth.getName());
    }

    @PostMapping("/{id}/return")
    @PreAuthorize("hasAuthority(CUSTOMER)")
    public void returnVideo(@PathVariable Long id, Authentication auth) {
        rentalService.returnVideo(id, auth.getName());
    }
}
