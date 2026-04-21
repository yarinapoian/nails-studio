package com.example.nails_studio.presentation.mapper;

import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.presentation.dto.StudioDto;
import org.springframework.stereotype.Component;

@Component
public class StudioDtoMapper {

    public Studio toDomain(StudioDto studioDto) {
        if (studioDto == null) {
            return null;
        }
        return new Studio(
                studioDto.getId(),
                studioDto.getAddress(),
                studioDto.getWorkingHours(),
                studioDto.getPhoneNumber()
        );
    }

    public StudioDto toDto(Studio studio) {
        if (studio == null) {
            return null;
        }
        StudioDto studioDto = new StudioDto();
        studioDto.setId(studio.getId());
        studioDto.setAddress(studio.getAddress());
        studioDto.setWorkingHours(studio.getWorkingHours());
        studioDto.setPhoneNumber(studio.getPhoneNumber());
        return studioDto;
    }
}
