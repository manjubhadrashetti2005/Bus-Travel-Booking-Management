
package com.bus.booking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bus.booking.entity.Bus;
import com.bus.booking.repository.BusInventoryRepository;

@Service
public class BusServiceImpl implements BusService {

    private final BusInventoryRepository busInventoryRepository;

    public BusServiceImpl(BusInventoryRepository busInventoryRepository) {
        this.busInventoryRepository = busInventoryRepository;
    }

    @Override
    public List<Bus> searchBuses(String source, String destination) {

        return busInventoryRepository
                .findBySourceIgnoreCaseAndDestinationIgnoreCaseAndIsActiveTrueOrderByDepartureTimeAsc(
                        source, destination);
    }
}
