package com.gymflow.gymflow_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.gymflow.gymflow_backend.entity.DietPlan;

public interface DietPlanRepository extends JpaRepository<DietPlan, Long>{
    Optional<DietPlan> findByMemberIdAndIsActiveTrue(Long memberId);

    @Modifying
    @Query("UPDATE DietPlan d SET d.isActive = false WHERE d.member.id = :memberId")
    void deactivateAllForMember(Long memberId);
}
