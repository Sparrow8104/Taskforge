package com.anchal.taskforge.service;


import com.anchal.taskforge.Exceptions.JobNotFoundException;
import com.anchal.taskforge.entity.Job;
import com.anchal.taskforge.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class JobService {

    private final JobRepository jobRepository;


    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job createJob(String type, String payload) {
        Job job = new Job();
        job.setType(type);
        job.setPayload(payload);
        job.setCreatedAt(Instant.now());
        job.setStatus("PENDING");
        job.setAttempts(0);
        job.setRunAt(Instant.now());
    return jobRepository.save(job);
    }

    public Job getJobById(Long id) throws JobNotFoundException {
        return jobRepository.findById(id).orElseThrow(() -> new JobNotFoundException("Job not found with id: " + id));
    }
}
