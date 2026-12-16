package com.anchal.taskforge.service;


import com.anchal.taskforge.Exceptions.JobNotFoundException;
import com.anchal.taskforge.entity.Job;
import com.anchal.taskforge.repository.JobRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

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
    return jobRepository.save(job);
    }

    public ResponseEntity<Job> getJobById(Long id) throws Exception {
        Job job= jobRepository.findById(id).orElseThrow(() -> new JobNotFoundException("Job not found with id: " + id));
        return ResponseEntity.ok(job);
    }
}
