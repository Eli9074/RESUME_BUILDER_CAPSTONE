package com.cs466.RESUMEBUILDER.entity_mappers;

import com.cs466.RESUMEBUILDER.data_transfer_objects.AwardDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.Award;

public class AwardMapper {
    public static Award toEntity(AwardDto dto, AppUser user) {
        Award award = new Award();
        award.setUser(user);
        award.setAwardType(dto.getAwardType());
        award.setAwardDescription(dto.getAwardDescription());
        award.setDateReceived(dto.getDateReceived());
        return award;
    }

    public static AwardDto toDto(Award award) {
        if (award == null) {
            return null;
        }

        AwardDto dto = new AwardDto();
        dto.setAwardType(award.getAwardType());
        dto.setAwardDescription(award.getAwardDescription());
        dto.setDateReceived(award.getDateReceived());
        return dto;
    }
}
