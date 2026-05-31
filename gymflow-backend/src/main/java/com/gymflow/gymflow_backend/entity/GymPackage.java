package com.gymflow.gymflow_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "gym_packages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GymPackage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    private Integer durationMonths;
    private Double price;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String features;
}
