package com.resumescreening.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

/**
 * DTO for Resume Scoring Response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumeScoreDTO {
    private Long candidateId;
    private String candidateName;
    private String email;
    private BigDecimal matchingScore;
    private BigDecimal skillMatchScore;
    private BigDecimal experienceMatchScore;
    private BigDecimal educationMatchScore;
    private String predictedRole;
    private String recommendation;
}
