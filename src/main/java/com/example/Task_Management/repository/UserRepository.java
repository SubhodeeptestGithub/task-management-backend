package com.example.Task_Management.repository;

import com.example.Task_Management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Custom method to find a user by their username (helpful later for login)
    Optional<User> findByUsername(String username);
}