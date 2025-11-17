package com.cs466.RESUMEBUILDER.entity_mappers;

import com.cs466.RESUMEBUILDER.data_transfer_objects.HardSkillDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.HardSkill;

public class HardSkillMapper {
    public static HardSkill toEntity(HardSkillDto dto, AppUser user) {
        HardSkill skill = new HardSkill();
        skill.setUser(user);
        skill.setDescription(dto.getDescription());
        return skill;
    }

    public static HardSkillDto toDto(HardSkill skill) {
        if (skill == null) {
            return null;
        }

        HardSkillDto dto = new HardSkillDto();
        dto.setDescription(skill.getDescription());
        return dto;
    }
}
