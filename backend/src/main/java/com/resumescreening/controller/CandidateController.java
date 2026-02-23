package com.resumescreening.controller;

import com.resumescreening.dto.ApiResponse;
import com.resumescreening.model.Candidate;
import com.resumescreening.model.ResumeAnalysis;
import com.resumescreening.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

/**
 * REST Controller for Candidate operations
 */
@RestController
@RequestMapping("/api/candidates")
@CrossOrigin(origins = "http://localhost:3000")
public class CandidateController {
    
    @Autowired
    private CandidateService candidateService;
    
    /**
     * Upload resume
     */
    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<Candidate>> uploadResume(
            @RequestParam("name") String name,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "phone", required = false) String phone,
            @RequestParam("file") MultipartFile file) {
        
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Please select a file"));
            }
            
            Candidate candidate = candidateService.uploadResume(name, email, phone, file);
            return ResponseEntity.ok(ApiResponse.success("Resume uploaded successfully", candidate));
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error uploading resume: " + e.getMessage()));
        }
    }
    
    /**
     * Get all candidates
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<Candidate>>> getAllCandidates() {
        try {
            List<Candidate> candidates = candidateService.getAllCandidates();
            return ResponseEntity.ok(ApiResponse.success("Candidates retrieved successfully", candidates));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error retrieving candidates: " + e.getMessage()));
        }
    }
    
    /**
     * Get candidate by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Candidate>> getCandidateById(@PathVariable Long id) {
        try {
            Candidate candidate = candidateService.getCandidateById(id);
            return ResponseEntity.ok(ApiResponse.success("Candidate retrieved successfully", candidate));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Candidate not found"));
        }
    }
    
    /**
     * Get resume analysis for candidate
     */
    @GetMapping("/{id}/analysis")
    public ResponseEntity<ApiResponse<ResumeAnalysis>> getResumeAnalysis(@PathVariable Long id) {
        try {
            ResumeAnalysis analysis = candidateService.getResumeAnalysis(id);
            return ResponseEntity.ok(ApiResponse.success("Analysis retrieved successfully", analysis));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Analysis not found"));
        }
    }
}
