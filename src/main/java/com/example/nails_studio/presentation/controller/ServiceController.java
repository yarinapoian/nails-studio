package com.example.nails_studio.presentation.controller;

import com.example.nails_studio.application.usecase.services.CreateServiceUseCase;
import com.example.nails_studio.application.usecase.services.DeleteServiceUseCase;
import com.example.nails_studio.application.usecase.services.GetServiceUseCase;
import com.example.nails_studio.application.usecase.services.UpdateServiceUseCase;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.presentation.dto.ServiceDto;
import com.example.nails_studio.presentation.mapper.ServiceDtoMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
public class ServiceController {

    private final CreateServiceUseCase createServiceUseCase;
    private final GetServiceUseCase getServiceUseCase;
    private final UpdateServiceUseCase updateServiceUseCase;
    private final DeleteServiceUseCase deleteServiceUseCase;
    private final ServiceDtoMapper serviceDtoMapper;

    @PostMapping("/services")
    public ResponseEntity<ServiceDto> createService(@RequestBody ServiceDto serviceDto) {
        Service service = createServiceUseCase.createService(
                serviceDto.getName(),
                serviceDto.getCost(),
                serviceDto.getCostOfMaterials(),
                serviceDto.getWorkTime()
        );
        return new ResponseEntity<>(serviceDtoMapper.toDto(service), HttpStatus.CREATED);
    }

    @GetMapping("/services/{id}")
    public ResponseEntity<ServiceDto> getServiceById(@PathVariable Long id) {
        return getServiceUseCase.getServiceById(id)
                .map(serviceDtoMapper::toDto)
                .map(serviceDto -> new ResponseEntity<>(serviceDto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/services")
    public ResponseEntity<List<ServiceDto>> getAllServices() {
        List<ServiceDto> services = getServiceUseCase.getAllServices().stream()
                .map(serviceDtoMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(services, HttpStatus.OK);
    }

    @PutMapping("/services/{id}")
    public ResponseEntity<ServiceDto> updateService(@PathVariable Long id, @RequestBody ServiceDto serviceDto) {
        return getServiceUseCase.getServiceById(id)
                .map(existingService -> {
                    existingService.setName(serviceDto.getName());
                    existingService.setCost(serviceDto.getCost());
                    existingService.setCostOfMaterials(serviceDto.getCostOfMaterials());
                    existingService.setWorkTime(serviceDto.getWorkTime());
                    Service updatedService = updateServiceUseCase.updateService(existingService);
                    return new ResponseEntity<>(serviceDtoMapper.toDto(updatedService), HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/services/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        deleteServiceUseCase.deleteServiceById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
