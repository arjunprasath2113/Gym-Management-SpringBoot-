package com.gymflow.gymflow_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.gymflow.gymflow_backend.entity.WorkoutPlan;

public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Long> {
    Optional<WorkoutPlan> findByMemberIdAndIsActiveTrue(Long memberId);

    @Modifying
    @Query("UPDATE WorkoutPlan w SET w.isActive = false WHERE w.member.id = :memberId")
    void deactivateAllForMember(Long memberId);


}
