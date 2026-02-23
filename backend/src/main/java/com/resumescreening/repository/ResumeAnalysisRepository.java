package com.resumescreening.repository;

import com.resumescreening.model.ResumeAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository interface for ResumeAnalysis entity
 */
@Repository
public interface ResumeAnalysisRepository extends JpaRepository<ResumeAnalysis, Long> {
    
    Optional<ResumeAnalysis> findByCandidateId(Long candidateId);
}
