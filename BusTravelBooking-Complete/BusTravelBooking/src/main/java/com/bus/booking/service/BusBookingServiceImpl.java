
package com.bus.booking.service;

import java.time.LocalDate;
import java.util.List;

import com.bus.booking.entity.Bus;
import com.bus.booking.repository.BusInventoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.bus.booking.dto.BusBookingDTO;
import com.bus.booking.entity.BusBooking;
import com.bus.booking.repository.BusRepository;

@Service
@Transactional
public class BusBookingServiceImpl implements BusBookingService {

    private final BusRepository repository;
    private final BusInventoryRepository busInventoryRepository;

    public BusBookingServiceImpl(
            BusRepository repository,
            BusInventoryRepository busInventoryRepository) {

        this.repository = repository;
        this.busInventoryRepository = busInventoryRepository;
    }

    private BusBookingDTO toDTO(BusBooking booking) {
        BusBookingDTO dto = new BusBookingDTO();
        dto.setBookingId(booking.getBookingId());
        dto.setPassengerName(booking.getPassengerName());
        dto.setBusNumber(booking.getBusNumber());
        dto.setSource(booking.getSource());
        dto.setDestination(booking.getDestination());
        dto.setTravelDate(booking.getTravelDate());
        dto.setSeatNumber(booking.getSeatNumber());
        dto.setTicketFare(booking.getTicketFare());
        return dto;
    }

    private BusBooking toEntity(BusBookingDTO dto) {
        BusBooking booking = new BusBooking();
        booking.setPassengerName(dto.getPassengerName());
        booking.setBusNumber(dto.getBusNumber());
        booking.setSource(dto.getSource());
        booking.setDestination(dto.getDestination());
        booking.setTravelDate(dto.getTravelDate());
        booking.setSeatNumber(dto.getSeatNumber());
        booking.setTicketFare(dto.getTicketFare());
        return booking;
    }

    private void validateBooking(BusBookingDTO dto, Integer currentId) {

        if (dto.getPassengerName() == null || dto.getPassengerName().trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Passenger name is required");
        }

        if (dto.getSource() == null || dto.getDestination() == null
                || dto.getBusNumber() == null || dto.getTravelDate() == null
                || dto.getSeatNumber() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "All booking details are required");
        }

        if (dto.getSource().trim().equalsIgnoreCase(dto.getDestination().trim())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Source and destination cannot be the same");
        }

        if (dto.getTravelDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Travel date cannot be in the past");
        }

        Bus bus = busInventoryRepository.findByBusNumberIgnoreCase(dto.getBusNumber())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Bus not found"));

        if (!Boolean.TRUE.equals(bus.getIsActive())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "This bus is currently unavailable");
        }

        if (!bus.getSource().equalsIgnoreCase(dto.getSource().trim())
                || !bus.getDestination().equalsIgnoreCase(dto.getDestination().trim())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Selected bus does not match the route");
        }

        // Seat number must satisfy assignment limit and actual bus capacity.
        int maximumSeat = Math.min(50, bus.getTotalSeats());

        if (dto.getSeatNumber() < 1 || dto.getSeatNumber() > maximumSeat) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Seat number must be between 1 and " + maximumSeat);
        }

        boolean duplicate;

        if (currentId == null) {
            duplicate = repository.existsByBusNumberAndTravelDateAndSeatNumber(
                    dto.getBusNumber(), dto.getTravelDate(), dto.getSeatNumber());
        } else {
            duplicate = repository.existsByBusNumberAndTravelDateAndSeatNumberAndBookingIdNot(
                    dto.getBusNumber(), dto.getTravelDate(), dto.getSeatNumber(), currentId);
        }

        if (duplicate) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This seat is already booked for this bus and travel date");
        }

        // Always take fare from the database, not from the frontend.
        dto.setTicketFare(bus.getTicketFare());
    }

    @Override
    public BusBookingDTO addBooking(BusBookingDTO dto) {
        validateBooking(dto, null);
        return toDTO(repository.save(toEntity(dto)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BusBookingDTO> getAllBookings() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BusBookingDTO getBookingById(Integer id) {
        BusBooking booking = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Booking not found with ID: " + id));
        return toDTO(booking);
    }

    @Override
    public BusBookingDTO updateBooking(Integer id, BusBookingDTO dto) {
        BusBooking existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Booking not found with ID: " + id));

        validateBooking(dto, id);
        existing.setPassengerName(dto.getPassengerName());
        existing.setBusNumber(dto.getBusNumber());
        existing.setSource(dto.getSource());
        existing.setDestination(dto.getDestination());
        existing.setTravelDate(dto.getTravelDate());
        existing.setSeatNumber(dto.getSeatNumber());
        existing.setTicketFare(dto.getTicketFare());
        return toDTO(repository.save(existing));
    }

    @Override
    public void cancelBooking(Integer id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Booking not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BusBookingDTO> searchByRoute(String source, String destination) {
        return repository.findBySourceIgnoreCaseAndDestinationIgnoreCase(source, destination)
                .stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BusBookingDTO> searchByDate(LocalDate travelDate) {
        return repository.findByTravelDate(travelDate)
                .stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BusBookingDTO> searchByPassenger(String passengerName) {
        return repository.findByPassengerNameIgnoreCase(passengerName)
                .stream().map(this::toDTO).toList();
    }

    // Get booked seat numbers for a particular bus and travel date
    @Override
    @Transactional(readOnly = true)
    public List<Integer> getBookedSeatNumbers(
            String busNumber, LocalDate travelDate) {

        return repository.findByBusNumberAndTravelDate(busNumber, travelDate)
                .stream()
                .map(BusBooking::getSeatNumber)
                .toList();
    }
}
