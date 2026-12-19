package com.joytravel.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.joytravel.entity.Route;

public interface RouteRepository extends JpaRepository<Route, Long> {

}