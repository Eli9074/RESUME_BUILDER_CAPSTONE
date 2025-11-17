package com.cs466.RESUMEBUILDER.entity_mappers;

import com.cs466.RESUMEBUILDER.data_transfer_objects.SoftSkillDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.SoftSkill;

public class SoftSkillMapper {
    public static SoftSkill toEntity(SoftSkillDto dto, AppUser user) {
        SoftSkill skill = new SoftSkill();
        skill.setUser(user);
        skill.setDescription(dto.getDescription());
        return skill;
    }

    public static SoftSkillDto toDto(SoftSkill skill) {
        if (skill == null) return null;

        SoftSkillDto dto = new SoftSkillDto();
        dto.setDescription(skill.getDescription());
        return dto;
    }
}
