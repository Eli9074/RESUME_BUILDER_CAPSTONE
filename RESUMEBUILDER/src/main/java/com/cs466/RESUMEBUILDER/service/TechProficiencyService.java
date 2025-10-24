package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.db_tables.TechProficiency;
import com.cs466.RESUMEBUILDER.repositories.TechProficiencyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TechProficiencyService {

    private final TechProficiencyRepository techProficiencyRepository;

    public TechProficiencyService(TechProficiencyRepository techProficiencyRepository) {
        this.techProficiencyRepository = techProficiencyRepository;
    }

    public List<TechProficiency> findTechProficienciesByUserId(Long userId) {
        return techProficiencyRepository.findAllByUser_Id(userId);
    }
}
