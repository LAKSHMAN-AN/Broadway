package com.example.broadway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.broadway.model.Booking;
import com.example.broadway.model.User;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
}