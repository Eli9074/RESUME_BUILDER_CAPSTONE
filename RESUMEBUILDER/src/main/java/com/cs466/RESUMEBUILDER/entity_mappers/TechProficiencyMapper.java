package com.cs466.RESUMEBUILDER.entity_mappers;

import com.cs466.RESUMEBUILDER.data_transfer_objects.TechProficiencyDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.TechProficiency;

public class TechProficiencyMapper {
    public static TechProficiency toEntity(TechProficiencyDto dto, AppUser user) {
        TechProficiency tp = new TechProficiency();
        tp.setUser(user);
        tp.setLanguage(dto.getLanguage());
        tp.setDescription(dto.getDescription());
        return tp;
    }
}
