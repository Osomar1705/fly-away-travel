package com.flyaway.travel.repository;

import com.flyaway.travel.model.Booking;
import com.flyaway.travel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserAndFlightDepartureTimeBetween(User user, LocalDateTime start, LocalDateTime end);
}
