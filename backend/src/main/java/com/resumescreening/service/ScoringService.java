package com.resumescreening.service;

import com.resumescreening.dto.ResumeScoreDTO;
import com.resumescreening.model.*;
import com.resumescreening.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service for scoring and ranking resumes
 */
@Service
public class ScoringService {
    
    @Autowired
    private ResumeScoreRepository resumeScoreRepository;
    
    @Autowired
    private CandidateRepository candidateRepository;
    
    @Autowired
    private JobDescriptionRepository jobDescriptionRepository;
    
    @Autowired
    private ResumeAnalysisRepository resumeAnalysisRepository;
    
    @Autowired
    private MLService mlService;
    
    /**
     * Score a single resume against a job description
     */
    public ResumeScore scoreResume(Long candidateId, Long jobId) {
        // Get candidate and job
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));
        JobDescription job = jobDescriptionRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job description not found"));
        ResumeAnalysis analysis = resumeAnalysisRepository.findByCandidateId(candidateId)
                .orElseThrow(() -> new RuntimeException("Resume analysis not found"));
        
        // Calculate matching score using ML service
        Map<String, Object> scoreData = mlService.calculateMatchingScore(
                analysis.getExtractedText(), 
                job.getDescription()
        );
        
        // Extract scores
        BigDecimal matchingScore = new BigDecimal(scoreData.getOrDefault("matching_score", 0.0).toString())
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal skillScore = new BigDecimal(scoreData.getOrDefault("skill_match_score", 0.0).toString())
                .setScale(2, RoundingMode.HALF_UP);
        
        // Calculate experience match
        BigDecimal experienceScore = calculateExperienceMatch(
                analysis.getExperienceYears(), 
                job.getExperienceRequired()
        );
        
        // Calculate education match (simplified)
        BigDecimal educationScore = new BigDecimal(75).setScale(2, RoundingMode.HALF_UP);
        
        // Predict job role
        String predictedRole = mlService.predictJobRole(analysis.getExtractedText());
        
        // Determine recommendation
        String recommendation = getRecommendation(matchingScore);
        
        // Save or update score
        ResumeScore resumeScore = resumeScoreRepository
                .findByCandidateIdAndJobId(candidateId, jobId)
                .orElse(new ResumeScore());
        
        resumeScore.setCandidateId(candidateId);
        resumeScore.setJobId(jobId);
        resumeScore.setMatchingScore(matchingScore);
        resumeScore.setSkillMatchScore(skillScore);
        resumeScore.setExperienceMatchScore(experienceScore);
        resumeScore.setEducationMatchScore(educationScore);
        resumeScore.setPredictedRole(predictedRole);
        resumeScore.setRecommendation(recommendation);
        
        return resumeScoreRepository.save(resumeScore);
    }
    
    /**
     * Score multiple resumes for a job
     */
    public List<ResumeScoreDTO> scoreAllResumesForJob(Long jobId) {
        List<Candidate> candidates = candidateRepository.findAll();
        List<ResumeScoreDTO> scores = new ArrayList<>();
        
        for (Candidate candidate : candidates) {
            try {
                ResumeScore score = scoreResume(candidate.getId(), jobId);
                scores.add(convertToDTO(score, candidate));
            } catch (Exception e) {
                // Skip candidates that can't be scored
                continue;
            }
        }
        
        // Sort by matching score descending
        return scores.stream()
                .sorted((a, b) -> b.getMatchingScore().compareTo(a.getMatchingScore()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get ranked resumes for a job
     */
    public List<ResumeScoreDTO> getRankedResumes(Long jobId) {
        List<ResumeScore> scores = resumeScoreRepository.findByJobIdOrderByMatchingScoreDesc(jobId);
        
        return scores.stream()
                .map(score -> {
                    Candidate candidate = candidateRepository.findById(score.getCandidateId()).orElse(null);
                    return convertToDTO(score, candidate);
                })
                .collect(Collectors.toList());
    }
    
    /**
     * Calculate experience match score
     */
    private BigDecimal calculateExperienceMatch(Integer candidateExp, Integer requiredExp) {
        if (requiredExp == null || requiredExp == 0) {
            return new BigDecimal(100);
        }
        
        if (candidateExp == null) {
            candidateExp = 0;
        }
        
        if (candidateExp >= requiredExp) {
            return new BigDecimal(100);
        } else {
            double percentage = ((double) candidateExp / requiredExp) * 100;
            return new BigDecimal(percentage).setScale(2, RoundingMode.HALF_UP);
        }
    }
    
    /**
     * Determine recommendation based on score
     */
    private String getRecommendation(BigDecimal score) {
        double scoreValue = score.doubleValue();
        
        if (scoreValue >= 80) {
            return "Highly Recommended";
        } else if (scoreValue >= 60) {
            return "Recommended";
        } else if (scoreValue >= 40) {
            return "Maybe";
        } else {
            return "Not Suitable";
        }
    }
    
    /**
     * Convert ResumeScore to DTO
     */
    private ResumeScoreDTO convertToDTO(ResumeScore score, Candidate candidate) {
        ResumeScoreDTO dto = new ResumeScoreDTO();
        dto.setCandidateId(score.getCandidateId());
        dto.setCandidateName(candidate != null ? candidate.getName() : "Unknown");
        dto.setEmail(candidate != null ? candidate.getEmail() : "");
        dto.setMatchingScore(score.getMatchingScore());
        dto.setSkillMatchScore(score.getSkillMatchScore());
        dto.setExperienceMatchScore(score.getExperienceMatchScore());
        dto.setEducationMatchScore(score.getEducationMatchScore());
        dto.setPredictedRole(score.getPredictedRole());
        dto.setRecommendation(score.getRecommendation());
        return dto;
    }
}
