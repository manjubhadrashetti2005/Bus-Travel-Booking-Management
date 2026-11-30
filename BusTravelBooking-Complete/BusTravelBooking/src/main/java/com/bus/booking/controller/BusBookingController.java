
package com.bus.booking.controller;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bus.booking.dto.BusBookingDTO;
import com.bus.booking.service.BusBookingService;

@RestController
@RequestMapping("/api/v1/bus-bookings")
public class BusBookingController {

    private final BusBookingService service;

    public BusBookingController(BusBookingService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BusBookingDTO> addBooking(@Valid @RequestBody BusBookingDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addBooking(dto));
    }

    @GetMapping
    public ResponseEntity<List<BusBookingDTO>> getAllBookings() {
        return ResponseEntity.ok(service.getAllBookings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusBookingDTO> getBookingById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getBookingById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BusBookingDTO> updateBooking(
            @PathVariable Integer id, @Valid @RequestBody BusBookingDTO dto) {
        return ResponseEntity.ok(service.updateBooking(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Integer id) {
        service.cancelBooking(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/reports/route")
    public ResponseEntity<List<BusBookingDTO>> searchByRoute(
            @RequestParam String source, @RequestParam(name = "dest") String destination) {
        return ResponseEntity.ok(service.searchByRoute(source, destination));
    }

    @GetMapping("/reports/date")
    public ResponseEntity<List<BusBookingDTO>> searchByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate travelDate) {
        return ResponseEntity.ok(service.searchByDate(travelDate));
    }

    @GetMapping("/reports/passenger")
    public ResponseEntity<List<BusBookingDTO>> searchByPassenger(
            @RequestParam String passengerName) {
        return ResponseEntity.ok(service.searchByPassenger(passengerName));
    }

    // Get booked seat numbers for a particular bus and travel date
    @GetMapping("/booked-seats")
    public ResponseEntity<List<Integer>> getBookedSeatNumbers(
            @RequestParam String busNumber,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate travelDate) {

        return ResponseEntity.ok(
                service.getBookedSeatNumbers(busNumber, travelDate));
    }
}
