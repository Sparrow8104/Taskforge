package com.anchal.taskforge.controller;
import com.anchal.taskforge.dtos.JobRequestDto;
import com.anchal.taskforge.entity.Job;
import com.anchal.taskforge.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping()
    public ResponseEntity<Job> createJob(@Valid @RequestBody JobRequestDto jobRequestDto) {
        Job job= jobService.createJob(jobRequestDto.getType(), jobRequestDto.getPayload());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(job);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJob(@Valid @PathVariable Long id) {
     Job job=jobService.getJobById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(job);
    }
}


