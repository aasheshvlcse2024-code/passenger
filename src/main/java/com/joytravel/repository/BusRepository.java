package com.joytravel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.joytravel.entity.Bus;

public interface BusRepository extends JpaRepository<Bus, Long> {

}