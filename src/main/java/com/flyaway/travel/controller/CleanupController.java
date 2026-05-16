package com.flyaway.travel.controller;

import com.flyaway.travel.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cleanup")
@RequiredArgsConstructor
public class CleanupController {

    private final BookingService bookingService;

    @DeleteMapping
    public ResponseEntity<Void> cleanup() {
        bookingService.cleanup();
        return ResponseEntity.noContent().build();
    }
}
