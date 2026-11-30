
package com.bus.booking.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bus.booking.entity.BusBooking;

public interface BusRepository extends JpaRepository<BusBooking, Integer> {

    List<BusBooking> findBySourceIgnoreCaseAndDestinationIgnoreCase(
            String source, String destination);

    List<BusBooking> findByTravelDate(LocalDate travelDate);

    List<BusBooking> findByPassengerNameIgnoreCase(String passengerName);

    boolean existsByBusNumberAndTravelDateAndSeatNumber(
            String busNumber, LocalDate travelDate, Integer seatNumber);

    boolean existsByBusNumberAndTravelDateAndSeatNumberAndBookingIdNot(
            String busNumber, LocalDate travelDate, Integer seatNumber, Integer bookingId);

    // Get all bookings for a particular bus and travel date
    List<BusBooking> findByBusNumberAndTravelDate(
            String busNumber, LocalDate travelDate);
}
