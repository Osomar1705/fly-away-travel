package com.flyaway.travel.service;

import com.flyaway.travel.dto.BookingRequestDto;
import com.flyaway.travel.dto.BookingResponseDto;
import com.flyaway.travel.model.Booking;
import com.flyaway.travel.model.Flight;
import com.flyaway.travel.model.User;
import com.flyaway.travel.repository.BookingRepository;
import com.flyaway.travel.repository.FlightRepository;
import com.flyaway.travel.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;

    @Transactional
    public BookingResponseDto bookFlight(BookingRequestDto request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        // Constraints
        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("Flight is full");
        }

        if (flight.getDepartureTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Cannot book past or in-transit flights");
        }

        // Avoid schedule conflicts
        List<Booking> conflicts = bookingRepository.findByUserAndFlightDepartureTimeBetween(
                user, flight.getDepartureTime().minusHours(2), flight.getDepartureTime().plusHours(2));
        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Schedule conflict with another booking");
        }

        // Book
        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        Booking booking = Booking.builder()
                .user(user)
                .flight(flight)
                .bookingDate(LocalDateTime.now())
                .build();
        Booking savedBooking = bookingRepository.save(booking);

        // Send email (save to file)
        sendConfirmationEmail(savedBooking);

        return mapToResponseDto(savedBooking);
    }

    public BookingResponseDto getBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return mapToResponseDto(booking);
    }

    private void sendConfirmationEmail(Booking booking) {
        String fileName = String.format("flight_booking_email_%d.txt", booking.getId());
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(String.format("Nombres: %s %s\n", booking.getUser().getFirstName(), booking.getUser().getLastName()));
            writer.write(String.format("Número de vuelo: %s\n", booking.getFlight().getFlightNumber()));
            writer.write(String.format("Fecha de salida: %s\n", booking.getFlight().getDepartureTime().format(DateTimeFormatter.ISO_DATE_TIME)));
            writer.write(String.format("Fecha de llegada: %s\n", booking.getFlight().getArrivalTime().format(DateTimeFormatter.ISO_DATE_TIME)));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private BookingResponseDto mapToResponseDto(Booking booking) {
        BookingResponseDto dto = new BookingResponseDto();
        dto.setId(booking.getId());
        dto.setUserId(booking.getUser().getId());
        dto.setUserName(booking.getUser().getFirstName() + " " + booking.getUser().getLastName());
        dto.setFlightNumber(booking.getFlight().flightNumber);
        dto.setBookingDate(booking.getBookingDate());
        return dto;
    }

    @Transactional
    public void cleanup() {
        bookingRepository.deleteAll();
        flightRepository.deleteAll();
        userRepository.deleteAll();
    }
}
