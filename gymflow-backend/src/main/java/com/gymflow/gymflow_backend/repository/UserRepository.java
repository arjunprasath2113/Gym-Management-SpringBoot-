package com.gymflow.gymflow_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gymflow.gymflow_backend.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
        Optional<User> findByEmail(String email);
        boolean exisexistsByEmail(String email);
}