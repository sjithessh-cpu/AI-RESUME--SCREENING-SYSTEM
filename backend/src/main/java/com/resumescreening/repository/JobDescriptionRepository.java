package com.resumescreening.repository;

import com.resumescreening.model.JobDescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for JobDescription entity
 */
@Repository
public interface JobDescriptionRepository extends JpaRepository<JobDescription, Long> {
    
    List<JobDescription> findByTitleContainingIgnoreCase(String title);
}
