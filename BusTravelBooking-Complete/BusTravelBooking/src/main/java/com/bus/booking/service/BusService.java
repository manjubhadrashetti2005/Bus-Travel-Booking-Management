
package com.bus.booking.service;

import java.util.List;
import com.bus.booking.entity.Bus;

public interface BusService {

    List<Bus> searchBuses(String source, String destination);

}
