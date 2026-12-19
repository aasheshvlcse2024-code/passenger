package com.joytravel.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.joytravel.entity.Bus;
import com.joytravel.repository.BusRepository;

@Service
public class BusService {

    private final BusRepository busRepository;

    public BusService(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    // Add Bus
    public Bus addBus(Bus bus) {
        return busRepository.save(bus);
    }

    // Get All Buses
    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    // Get Bus By ID
    public Optional<Bus> getBusById(Long id) {
        return busRepository.findById(id);
    }

    // Update Bus
    public Bus updateBus(Long id, Bus bus) {

        Bus existingBus = busRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        existingBus.setBusName(bus.getBusName());
        existingBus.setBusNumber(bus.getBusNumber());
        existingBus.setBusType(bus.getBusType());
        existingBus.setTotalSeats(bus.getTotalSeats());

        return busRepository.save(existingBus);
    }

    // Delete Bus
    public void deleteBus(Long id) {
        busRepository.deleteById(id);
    }
}