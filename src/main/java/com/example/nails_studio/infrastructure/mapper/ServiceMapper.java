package com.example.nails_studio.infrastructure.mapper;

import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.infrastructure.models.ServiceEntity;
import org.springframework.stereotype.Component;

@Component
public class ServiceMapper {

    public Service toDomain(ServiceEntity serviceEntity) {
        if (serviceEntity == null) {
            return null;
        }
        return new Service(
                serviceEntity.getService_id(),
                serviceEntity.getName(),
                serviceEntity.getCost(),
                serviceEntity.getCostOfMaterials(),
                serviceEntity.getWorkTime()
        );
    }

    public ServiceEntity toEntity(Service service) {
        if (service == null) {
            return null;
        }
        ServiceEntity serviceEntity = new ServiceEntity();
        serviceEntity.setService_id(service.getId());
        serviceEntity.setName(service.getName());
        serviceEntity.setCost(service.getCost());
        serviceEntity.setCostOfMaterials(service.getCostOfMaterials());
        serviceEntity.setWorkTime(service.getWorkTime());
        return serviceEntity;
    }
}
