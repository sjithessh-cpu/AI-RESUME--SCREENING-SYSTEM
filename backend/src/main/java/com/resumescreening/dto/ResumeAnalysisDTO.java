package com.resumescreening.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for Resume Analysis Response from ML Service
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumeAnalysisDTO {
    private String extractedText;
    private String skills;
    private String education;
    private Integer experienceYears;
}
