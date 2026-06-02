package com.gymflow.gymflow_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gymflow.gymflow_backend.entity.Member;
import java.util.* ;
import java.util.List;



public interface MemberRepository extends JpaRepository<Member, Long>{
    Optional<Member> findByUserId(Long userId);
    List<Member> findByTrainerId(Long trainerId);
}
