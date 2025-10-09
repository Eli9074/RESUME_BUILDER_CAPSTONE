package com.cs466.RESUMEBUILDER.entity_mappers;

import com.cs466.RESUMEBUILDER.data_transfer_objects.EducationDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.Education;

public class EducationMapper {
    public static Education toEntity(EducationDto dto, AppUser user) {
        Education education = new Education();
        education.setUser(user);
        education.setSchoolName(dto.getSchoolName());
        education.setFormOfEducation(dto.getFormOfEducation());
        education.setDegree(dto.getDegree());
        education.setFieldOfStudy(dto.getFieldOfStudy());
        education.setLocation(dto.getLocation());
        education.setStartDate(dto.getStartDate());
        education.setEndDate(dto.getEndDate());
        return education;
    }
}
