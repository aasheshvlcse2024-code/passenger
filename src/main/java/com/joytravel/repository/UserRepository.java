package com.joytravel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.joytravel.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}