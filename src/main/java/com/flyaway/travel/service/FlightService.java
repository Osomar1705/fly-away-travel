package com.flyaway.travel.service;

import com.flyaway.travel.dto.FlightCreateDto;
import com.flyaway.travel.model.Flight;
import com.flyaway.travel.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;
    private final ModelMapper modelMapper;

    public Flight createFlight(FlightCreateDto request) {
        if (request.getDepartureTime().isAfter(request.getArrivalTime())) {
            throw new IllegalArgumentException("Departure time must be before arrival time");
        }
        Flight flight = modelMapper.map(request, Flight.class);
        return flightRepository.save(flight);
    }

    public List<Flight> searchFlights(String flightNumber, String airline, LocalDateTime startDate, LocalDateTime endDate) {
        return flightRepository.searchFlights(flightNumber, airline, startDate, endDate);
    }

    public Flight getFlightById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found"));
    }
}
