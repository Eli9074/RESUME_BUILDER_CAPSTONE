package com.cs466.RESUMEBUILDER.entity_mappers;

import com.cs466.RESUMEBUILDER.data_transfer_objects.CertificationDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.Certification;

public class CertificationMapper {
    public static Certification toEntity(CertificationDto dto, AppUser user) {
        Certification cert = new Certification();
        cert.setUser(user);
        cert.setDescription(dto.getDescription());
        cert.setDateReceived(dto.getDateReceived());
        cert.setDateExpired(dto.getDateExpired());
        return cert;
    }

    public static CertificationDto toDto(Certification cert) {
        if (cert == null) {
            return null;
        }

        CertificationDto dto = new CertificationDto();
        dto.setDescription(cert.getDescription());
        dto.setDateReceived(cert.getDateReceived());
        dto.setDateExpired(cert.getDateExpired());
        return dto;
    }
}
