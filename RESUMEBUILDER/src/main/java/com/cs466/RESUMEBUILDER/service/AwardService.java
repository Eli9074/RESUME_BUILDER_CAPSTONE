// src/main/java/com/cs466/RESUMEBUILDER/service/AwardService.java
package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.db_tables.Award;
import com.cs466.RESUMEBUILDER.repositories.AwardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AwardService {

    private final AwardRepository awardRepository;

    // Constructor for injecting the repo
    public AwardService(AwardRepository awardRepository) {
        this.awardRepository = awardRepository;
    }

    // Keep it same style as EducationService
    public List<Award> findAwardsByUserId(Long userId) {
        // NOTE: Award has @ManyToOne AppUser user; so use property navigation
        return awardRepository.findAllByUser_Id(userId);
    }
}
