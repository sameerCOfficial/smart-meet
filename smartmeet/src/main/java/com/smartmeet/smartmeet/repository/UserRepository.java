package com.smartmeet.smartmeet.repository;

import com.smartmeet.smartmeet.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
