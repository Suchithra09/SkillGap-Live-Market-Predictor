package com.skillgap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skillgap.entity.Job;

public interface JobRepository
        extends JpaRepository<Job, Long> {

}