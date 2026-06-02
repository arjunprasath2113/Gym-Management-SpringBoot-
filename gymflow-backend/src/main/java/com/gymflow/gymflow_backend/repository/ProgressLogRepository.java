package com.gymflow.gymflow_backend.repository;

import org.springframework.data.jpa.repository.*;

import com.gymflow.gymflow_backend.entity.ProgressLog;
import java.util.*;

public interface ProgressLogRepository extends JpaRepository<ProgressLog, Long>{
    List<ProgressLog> findByMemberIdOrderByDateDesc(Long memberId);
}
