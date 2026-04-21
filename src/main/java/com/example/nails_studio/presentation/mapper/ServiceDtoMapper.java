package com.example.nails_studio.presentation.mapper;

import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.presentation.dto.ServiceDto;
import org.springframework.stereotype.Component;

@Component
public class ServiceDtoMapper {

    public Service toDomain(ServiceDto serviceDto) {
        if (serviceDto == null) {
            return null;
        }
        return new Service(
                serviceDto.getId(),
                serviceDto.getName(),
                serviceDto.getCost(),
                serviceDto.getCostOfMaterials(),
                serviceDto.getWorkTime()
        );
    }

    public ServiceDto toDto(Service service) {
        if (service == null) {
            return null;
        }
        ServiceDto serviceDto = new ServiceDto();
        serviceDto.setId(service.getId());
        serviceDto.setName(service.getName());
        serviceDto.setCost(service.getCost());
        serviceDto.setCostOfMaterials(service.getCostOfMaterials());
        serviceDto.setWorkTime(service.getWorkTime());
        return serviceDto;
    }
}
