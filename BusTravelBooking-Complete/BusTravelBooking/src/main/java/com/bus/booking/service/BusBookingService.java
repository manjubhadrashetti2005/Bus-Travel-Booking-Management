
package com.bus.booking.service;

import java.time.LocalDate;
import java.util.List;

import com.bus.booking.dto.BusBookingDTO;

public interface BusBookingService {

    BusBookingDTO addBooking(BusBookingDTO dto);

    List<BusBookingDTO> getAllBookings();

    BusBookingDTO getBookingById(Integer id);

    BusBookingDTO updateBooking(Integer id, BusBookingDTO dto);

    void cancelBooking(Integer id);

    List<BusBookingDTO> searchByRoute(String source, String destination);

    List<BusBookingDTO> searchByDate(LocalDate travelDate);

    List<BusBookingDTO> searchByPassenger(String passengerName);

    // Get booked seat numbers for a particular bus and travel date
    List<Integer> getBookedSeatNumbers(String busNumber, LocalDate travelDate);
}
