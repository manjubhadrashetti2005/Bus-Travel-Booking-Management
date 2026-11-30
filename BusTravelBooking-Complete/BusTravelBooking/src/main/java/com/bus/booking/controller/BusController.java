
package com.bus.booking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bus.booking.entity.Bus;
import com.bus.booking.service.BusService;

@RestController
@RequestMapping("/api/v1/buses")
public class BusController {

    private final BusService busService;

    public BusController(BusService busService) {
        this.busService = busService;
    }

  
    @GetMapping("/search")
    public List<Bus> searchBuses(
            @RequestParam String source,
            @RequestParam String destination) {

        System.out.println("========== BUS SEARCH ==========");
        System.out.println("Source received: " + source);
        System.out.println("Destination received: " + destination);

        List<Bus> buses = busService.searchBuses(source, destination);

        System.out.println("Number of buses found: " + buses.size());

        return buses;
    }
}
