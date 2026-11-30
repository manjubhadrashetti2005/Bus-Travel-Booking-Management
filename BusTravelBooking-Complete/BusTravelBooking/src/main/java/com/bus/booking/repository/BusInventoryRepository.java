
package com.bus.booking.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bus.booking.entity.Bus;

@Repository
public interface BusInventoryRepository
        extends JpaRepository<Bus, Integer> {

    List<Bus> findBySourceIgnoreCaseAndDestinationIgnoreCaseAndIsActiveTrueOrderByDepartureTimeAsc(
            String source, String destination);
    Optional<Bus> findByBusNumberIgnoreCase(String busNumber);
}


