package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.db_tables.Education;
import com.cs466.RESUMEBUILDER.repositories.EducationRepository;

import java.util.List;

public class EducationService {
    private final EducationRepository educationRepository;

    //Constructor for injecting the repo
    public EducationService(EducationRepository educationRepository) {
        this.educationRepository = educationRepository;
    }

    public List<Education> findEducationByUserId(Long userId) {
        return educationRepository.findByUserId(userId);
    }

}
