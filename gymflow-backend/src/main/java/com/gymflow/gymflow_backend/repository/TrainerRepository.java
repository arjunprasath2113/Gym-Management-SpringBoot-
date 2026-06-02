package com.gymflow.gymflow_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gymflow.gymflow_backend.entity.Trainer;
import java.util.*;

public interface TrainerRepository extends JpaRepository<Trainer, Long>{
    Optional<Trainer> findByUserId(Long userId);
}
