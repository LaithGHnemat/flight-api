package com.hackerrank.api.services;

import com.hackerrank.api.model.Flight;
import com.hackerrank.api.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepository repository;

    public Flight createFlight(Flight flight) {
        return repository.save(flight);
    }

    public List<Flight> getAllFlights(String origin, String orderBy) {
        List<Flight> flights = (origin != null && !origin.isEmpty())
                ? repository.findByOrigin(origin)
                : repository.findAll();

        if ("destination".equals(orderBy)) {
            flights = flights.stream()
                    .sorted(Comparator.comparing(Flight::getDestination)
                            .thenComparing(Flight::getId))
                    .collect(Collectors.toList());
        } else if ("-destination".equals(orderBy)) {
            flights = flights.stream()
                    .sorted(Comparator.comparing(Flight::getDestination).reversed()
                            .thenComparing(Flight::getId))
                    .collect(Collectors.toList());
        } else {
            flights = flights.stream()
                    .sorted(Comparator.comparing(Flight::getId))
                    .collect(Collectors.toList());
        }

        return flights;
    }

    public Optional<Flight> getFlightById(Long id) {
        return repository.findById(id);
    }
}