package com.resumescreening.controller;

import com.resumescreening.dto.ApiResponse;
import com.resumescreening.model.JobDescription;
import com.resumescreening.repository.JobDescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Job Description operations
 */
@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:3000")
public class JobController {
    
    @Autowired
    private JobDescriptionRepository jobRepository;
    
    /**
     * Create job description
     */
    @PostMapping
    public ResponseEntity<ApiResponse<JobDescription>> createJob(@RequestBody JobDescription job) {
        try {
            JobDescription savedJob = jobRepository.save(job);
            return ResponseEntity.ok(ApiResponse.success("Job created successfully", savedJob));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error creating job: " + e.getMessage()));
        }
    }
    
    /**
     * Get all jobs
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<JobDescription>>> getAllJobs() {
        try {
            List<JobDescription> jobs = jobRepository.findAll();
            return ResponseEntity.ok(ApiResponse.success("Jobs retrieved successfully", jobs));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error retrieving jobs: " + e.getMessage()));
        }
    }
    
    /**
     * Get job by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<JobDescription>> getJobById(@PathVariable Long id) {
        try {
            JobDescription job = jobRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Job not found"));
            return ResponseEntity.ok(ApiResponse.success("Job retrieved successfully", job));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Job not found"));
        }
    }
    
    /**
     * Update job
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<JobDescription>> updateJob(
            @PathVariable Long id, 
            @RequestBody JobDescription jobDetails) {
        try {
            JobDescription job = jobRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Job not found"));
            
            job.setTitle(jobDetails.getTitle());
            job.setDescription(jobDetails.getDescription());
            job.setRequiredSkills(jobDetails.getRequiredSkills());
            job.setExperienceRequired(jobDetails.getExperienceRequired());
            
            JobDescription updatedJob = jobRepository.save(job);
            return ResponseEntity.ok(ApiResponse.success("Job updated successfully", updatedJob));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error updating job: " + e.getMessage()));
        }
    }
    
    /**
     * Delete job
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteJob(@PathVariable Long id) {
        try {
            jobRepository.deleteById(id);
            return ResponseEntity.ok(ApiResponse.success("Job deleted successfully", null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error deleting job: " + e.getMessage()));
        }
    }
}
