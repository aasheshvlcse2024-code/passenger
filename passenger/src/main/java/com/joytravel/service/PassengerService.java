
package com.joytravel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.joytravel.entity.Passenger;
import com.joytravel.repository.PassengerRepository;

@Service
public class PassengerService {

    private final PassengerRepository passengerRepository;

    public PassengerService(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    // Add Passenger
    public Passenger addPassenger(Passenger passenger) {
        return passengerRepository.save(passenger);
    }

    // Get All Passengers
    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    // Get Passenger By ID
    public Passenger getPassengerById(Long id) {
        return passengerRepository.findById(id).orElse(null);
    }

    // Update Passenger
    public Passenger updatePassenger(Long id, Passenger passenger) {
        passenger.setId(id);
        return passengerRepository.save(passenger);
    }

    // Delete Passenger
    public void deletePassenger(Long id) {
        passengerRepository.deleteById(id);
    }
}
