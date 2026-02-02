package com.db.data.repository;

import com.db.data.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByUserId (Long userId);

    Optional<JobApplication> findByJobIdAndUserId(Long jobId, Long userId);
}