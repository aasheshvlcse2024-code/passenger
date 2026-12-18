
package com.joytravel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.joytravel.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {

}
