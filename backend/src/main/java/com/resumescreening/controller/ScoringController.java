package com.resumescreening.controller;

import com.resumescreening.dto.ApiResponse;
import com.resumescreening.dto.ResumeScoreDTO;
import com.resumescreening.model.ResumeScore;
import com.resumescreening.service.ScoringService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Resume Scoring and Ranking
 */
@RestController
@RequestMapping("/api/scoring")
@CrossOrigin(origins = "http://localhost:3000")
public class ScoringController {
    
    @Autowired
    private ScoringService scoringService;
    
    /**
     * Score a single resume against a job
     */
    @PostMapping("/score")
    public ResponseEntity<ApiResponse<ResumeScore>> scoreResume(
            @RequestParam Long candidateId,
            @RequestParam Long jobId) {
        try {
            ResumeScore score = scoringService.scoreResume(candidateId, jobId);
            return ResponseEntity.ok(ApiResponse.success("Resume scored successfully", score));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error scoring resume: " + e.getMessage()));
        }
    }
    
    /**
     * Score all resumes for a specific job
     */
    @PostMapping("/score-all/{jobId}")
    public ResponseEntity<ApiResponse<List<ResumeScoreDTO>>> scoreAllResumes(@PathVariable Long jobId) {
        try {
            List<ResumeScoreDTO> scores = scoringService.scoreAllResumesForJob(jobId);
            return ResponseEntity.ok(ApiResponse.success("All resumes scored successfully", scores));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error scoring resumes: " + e.getMessage()));
        }
    }
    
    /**
     * Get ranked resumes for a job
     */
    @GetMapping("/ranked/{jobId}")
    public ResponseEntity<ApiResponse<List<ResumeScoreDTO>>> getRankedResumes(@PathVariable Long jobId) {
        try {
            List<ResumeScoreDTO> rankedResumes = scoringService.getRankedResumes(jobId);
            return ResponseEntity.ok(ApiResponse.success("Ranked resumes retrieved successfully", rankedResumes));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error retrieving ranked resumes: " + e.getMessage()));
        }
    }
}
