package com.resumescreening.service;

import com.resumescreening.model.Candidate;
import com.resumescreening.model.ResumeAnalysis;
import com.resumescreening.repository.CandidateRepository;
import com.resumescreening.repository.ResumeAnalysisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.Map;

/**
 * Service for managing candidates and their resumes
 */
@Service
public class CandidateService {
    
    @Autowired
    private CandidateRepository candidateRepository;
    
    @Autowired
    private ResumeAnalysisRepository resumeAnalysisRepository;
    
    @Autowired
    private FileStorageService fileStorageService;
    
    @Autowired
    private MLService mlService;
    
    /**
     * Upload and process resume
     */
    public Candidate uploadResume(String name, String email, String phone, MultipartFile file) {
        // Check if candidate already exists
        if (email != null && candidateRepository.existsByEmail(email)) {
            throw new RuntimeException("Candidate with this email already exists");
        }
        
        // Store file
        String filePath = fileStorageService.storeFile(file);
        
        // Create candidate
        Candidate candidate = new Candidate();
        candidate.setName(name);
        candidate.setEmail(email);
        candidate.setPhone(phone);
        candidate.setResumeFilePath(filePath);
        candidate = candidateRepository.save(candidate);
        
        // Analyze resume
        analyzeResume(candidate.getId(), filePath);
        
        return candidate;
    }
    
    /**
     * Analyze resume using ML service
     */
    public ResumeAnalysis analyzeResume(Long candidateId, String filePath) {
        try {
            // Extract text
            String extractedText = fileStorageService.extractText(filePath);
            
            // Call ML service for analysis
            Map<String, Object> analysis = mlService.analyzeResume(filePath);
            
            // Create resume analysis record
            ResumeAnalysis resumeAnalysis = new ResumeAnalysis();
            resumeAnalysis.setCandidateId(candidateId);
            resumeAnalysis.setExtractedText(extractedText);
            resumeAnalysis.setSkills(analysis.getOrDefault("skills", "").toString());
            resumeAnalysis.setEducation(analysis.getOrDefault("education", "").toString());
            resumeAnalysis.setExperienceYears((Integer) analysis.getOrDefault("experience_years", 0));
            
            return resumeAnalysisRepository.save(resumeAnalysis);
        } catch (Exception e) {
            throw new RuntimeException("Error analyzing resume: " + e.getMessage());
        }
    }
    
    /**
     * Get all candidates
     */
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }
    
    /**
     * Get candidate by ID
     */
    public Candidate getCandidateById(Long id) {
        return candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));
    }
    
    /**
     * Get resume analysis for candidate
     */
    public ResumeAnalysis getResumeAnalysis(Long candidateId) {
        return resumeAnalysisRepository.findByCandidateId(candidateId)
                .orElseThrow(() -> new RuntimeException("Resume analysis not found"));
    }
}
