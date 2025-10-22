package com.cs466.RESUMEBUILDER.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cs466.RESUMEBUILDER.db_tables.Certification;
import com.cs466.RESUMEBUILDER.repositories.CertificationRepository;

@Service
public class CertificationService {

    private final CertificationRepository certificationRepository;

    public CertificationService(CertificationRepository certificationRepository) {
        this.certificationRepository = certificationRepository;
    }

    public List<Certification> findCertificationsByUserId(Long userId) {
        return certificationRepository.findAllByUser_Id(userId);
    }
}
