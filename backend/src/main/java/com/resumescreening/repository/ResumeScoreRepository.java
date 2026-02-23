package com.resumescreening.repository;

import com.resumescreening.model.ResumeScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for ResumeScore entity
 */
@Repository
public interface ResumeScoreRepository extends JpaRepository<ResumeScore, Long> {
    
    Optional<ResumeScore> findByCandidateIdAndJobId(Long candidateId, Long jobId);
    
    List<ResumeScore> findByJobIdOrderByMatchingScoreDesc(Long jobId);
    
    List<ResumeScore> findByCandidateId(Long candidateId);
    
    @Query("SELECT rs FROM ResumeScore rs WHERE rs.jobId = :jobId ORDER BY rs.matchingScore DESC")
    List<ResumeScore> findTopCandidatesForJob(Long jobId);
}
