package com.flyaway.travel.controller;

import com.flyaway.travel.dto.BookingRequestDto;
import com.flyaway.travel.dto.BookingResponseDto;
import com.flyaway.travel.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/flights/book")
    public ResponseEntity<BookingResponseDto> bookFlight(@Valid @RequestBody BookingRequestDto request) {
        return ResponseEntity.ok(bookingService.bookFlight(request));
    }

    @GetMapping("/flight/book/{id}")
    public ResponseEntity<BookingResponseDto> getBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBooking(id));
    }
}
