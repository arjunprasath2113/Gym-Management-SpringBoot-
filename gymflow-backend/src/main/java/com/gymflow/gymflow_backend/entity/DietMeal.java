package com.gymflow.gymflow_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "diet_meals")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DietMeal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "diet_plan_id", nullable = false)
    private DietPlan dietPlan;

    private String mealTime;
    private String foodItems;
    private Integer calories;
}