package com.example.broadway.controller;

import org.springframework.web.bind.annotation.*;
import com.example.broadway.model.Booking;
import com.example.broadway.model.User;
import com.example.broadway.service.BookingService;
import com.example.broadway.service.UserService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:3000")
public class BookingController {
    private final BookingService bookingService;
    private final UserService userService;

    public BookingController(BookingService bookingService, UserService userService) {
        this.bookingService = bookingService;
        this.userService = userService;
    }

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) { 
        return bookingService.save(booking); 
    }

    @GetMapping("/{userId}")
    public List<Booking> getUserBookings(@PathVariable Long userId) {
        Optional<User> userOpt = userService.getUserById(userId);
        return userOpt.map(bookingService::getUserBookings).orElse(null);
    }
}