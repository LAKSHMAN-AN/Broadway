package com.example.broadway.service;

import org.springframework.stereotype.Service;
import com.example.broadway.model.Booking;
import com.example.broadway.model.User;
import com.example.broadway.repository.BookingRepository;

import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) { 
        this.bookingRepository = bookingRepository; 
    }

    public Booking save(Booking booking) { 
        return bookingRepository.save(booking); 
    }

    public List<Booking> getUserBookings(User user) { 
        return bookingRepository.findByUser(user); 
    }
}