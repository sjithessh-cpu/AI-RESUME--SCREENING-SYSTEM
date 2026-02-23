package com.resumescreening.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

/**
 * Service for communicating with Python ML Service
 */
@Service
public class MLService {
    
    @Value("${ml.service.url}")
    private String mlServiceUrl;
    
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    
    public MLService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }
    
    /**
     * Analyze resume using ML service
     */
    public Map<String, Object> analyzeResume(String filePath) {
        try {
            String url = mlServiceUrl + "/api/analyze-resume";
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);
            
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            body.add("file", new FileSystemResource(filePath));
            
            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
            
            String response = restTemplate.postForObject(url, requestEntity, String.class);
            return objectMapper.readValue(response, Map.class);
            
        } catch (Exception e) {
            throw new RuntimeException("Error calling ML service: " + e.getMessage());
        }
    }
    
    /**
     * Calculate matching score between resume and job description
     */
    public Map<String, Object> calculateMatchingScore(String resumeText, String jobDescription) {
        try {
            String url = mlServiceUrl + "/api/match-resume";
            
            Map<String, String> request = new HashMap<>();
            request.put("resume_text", resumeText);
            request.put("job_description", jobDescription);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(request, headers);
            
            String response = restTemplate.postForObject(url, requestEntity, String.class);
            return objectMapper.readValue(response, Map.class);
            
        } catch (Exception e) {
            throw new RuntimeException("Error calculating match score: " + e.getMessage());
        }
    }
    
    /**
     * Predict best job role for resume
     */
    public String predictJobRole(String resumeText) {
        try {
            String url = mlServiceUrl + "/api/predict-role";
            
            Map<String, String> request = new HashMap<>();
            request.put("resume_text", resumeText);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(request, headers);
            
            String response = restTemplate.postForObject(url, requestEntity, String.class);
            JsonNode jsonNode = objectMapper.readTree(response);
            return jsonNode.get("predicted_role").asText();
            
        } catch (Exception e) {
            return "Unknown";
        }
    }
}
