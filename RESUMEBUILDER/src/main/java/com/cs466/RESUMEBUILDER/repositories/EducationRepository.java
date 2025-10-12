package com.cs466.RESUMEBUILDER.repositories;

import com.cs466.RESUMEBUILDER.db_tables.Education;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EducationRepository extends JpaRepository<Education, Long> {
    // add db queries here
    // get all education entries for a given user
    List<Education> findByUserId(Long userId);
}
