package com.example.nails_studio.infrastructure.mapper;

import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.infrastructure.models.StudioEntity;
import org.springframework.stereotype.Component;

@Component
public class StudioMapper {

    public Studio toDomain(StudioEntity studioEntity) {
        if (studioEntity == null) {
            return null;
        }
        return new Studio(
                studioEntity.getStudio_id(),
                studioEntity.getAddress(),
                studioEntity.getWorkingHours(),
                studioEntity.getPhoneNumber()
        );
    }

    public StudioEntity toEntity(Studio studio) {
        if (studio == null) {
            return null;
        }
        StudioEntity studioEntity = new StudioEntity();
        studioEntity.setStudio_id(studio.getId());
        studioEntity.setAddress(studio.getAddress());
        studioEntity.setWorkingHours(studio.getWorkingHours());
        studioEntity.setPhoneNumber(studio.getPhoneNumber());
        return studioEntity;
    }
}
