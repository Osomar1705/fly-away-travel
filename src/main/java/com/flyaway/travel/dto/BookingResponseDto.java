package com.flyaway.travel.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingResponseDto {
    private Long id;
    private Long userId;
    private String userName;
    private String flightNumber;
    private LocalDateTime bookingDate;
}
