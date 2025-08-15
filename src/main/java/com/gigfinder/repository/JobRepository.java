package com.gigfinder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gigfinder.model.Job;
import com.gigfinder.model.enums.JobStatus;  // ← Add this import
import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByStatus(JobStatus status);  // ← Use JobStatus instead of String
    List<Job> findByCategoryId(Long categoryId);
    List<Job> findByStatusOrderByCreatedAtDesc(JobStatus status);  // ← Use JobStatus
}
