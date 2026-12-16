package com.anchal.taskforge.repository;

import com.anchal.taskforge.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


public interface JobRepository extends JpaRepository<Job,Long> {
    Optional<Job> getJobById(Long id) ;
}
