package com.joytravel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.joytravel.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

}