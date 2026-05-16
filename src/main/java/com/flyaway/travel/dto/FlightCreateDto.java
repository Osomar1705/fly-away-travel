package com.flyaway.travel.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FlightCreateDto {
    @NotBlank
    @Size(max = 6)
    @Pattern(regexp = "^[A-Z0-9]{1,6}$", message = "Flight number must be alphanumeric and max 6 characters")
    private String flightNumber;

    @NotBlank
    private String airline;

    @NotNull
    private LocalDateTime departureTime;

    @NotNull
    private LocalDateTime arrivalTime;

    @NotNull
    @Min(value = 1, message = "Available seats must be greater than 0")
    private Integer availableSeats;
}
