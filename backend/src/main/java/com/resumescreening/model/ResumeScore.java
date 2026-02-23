package com.resumescreening.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entity class for storing resume scoring results
 */
@Entity
@Table(name = "resume_scores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumeScore {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "candidate_id", nullable = false)
    private Long candidateId;
    
    @Column(name = "job_id", nullable = false)
    private Long jobId;
    
    @Column(name = "matching_score", nullable = false, precision = 5, scale = 2)
    private BigDecimal matchingScore;
    
    @Column(name = "skill_match_score", precision = 5, scale = 2)
    private BigDecimal skillMatchScore;
    
    @Column(name = "experience_match_score", precision = 5, scale = 2)
    private BigDecimal experienceMatchScore;
    
    @Column(name = "education_match_score", precision = 5, scale = 2)
    private BigDecimal educationMatchScore;
    
    @Column(name = "predicted_role")
    private String predictedRole;
    
    @Column(length = 50)
    private String recommendation;
    
    @Column(name = "scored_at")
    private LocalDateTime scoredAt;
    
    @PrePersist
    protected void onCreate() {
        scoredAt = LocalDateTime.now();
    }
}
