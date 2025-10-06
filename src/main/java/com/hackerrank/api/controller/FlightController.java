package com.hackerrank.api.controller;


import com.hackerrank.api.model.Flight;
import com.hackerrank.api.services.FlightService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/flight")
public class FlightController {

    private final FlightService service;

    public FlightController(FlightService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Flight> createFlight(@RequestBody Flight flight) {
        Flight saved = service.createFlight(flight);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Flight>> getFlights(
            @RequestParam(required = false) String origin,
            @RequestParam(required = false) String orderBy) {

        List<Flight> flights = service.getAllFlights(origin, orderBy);
        return ResponseEntity.ok(flights);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable Integer id) {
        Flight flight = service.getFlightById(id);
        if (flight == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(flight);
    }
}