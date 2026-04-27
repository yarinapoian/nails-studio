package com.example.nails_studio.presentation.controller;

import com.example.nails_studio.application.command.services.CreateServiceCommand;
import com.example.nails_studio.application.command.services.DeleteServiceCommand;
import com.example.nails_studio.application.command.services.UpdateServiceCommand;
import com.example.nails_studio.application.command.services.handler.CreateServiceCommandHandler;
import com.example.nails_studio.application.command.services.handler.DeleteServiceCommandHandler;
import com.example.nails_studio.application.command.services.handler.UpdateServiceCommandHandler;
import com.example.nails_studio.application.query.services.GetAllServicesQuery;
import com.example.nails_studio.application.query.services.GetServiceByIdQuery;
import com.example.nails_studio.application.query.services.handler.GetAllServicesQueryHandler;
import com.example.nails_studio.application.query.services.handler.GetServiceByIdQueryHandler;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.presentation.dto.ServiceDto;
import com.example.nails_studio.presentation.mapper.ServiceDtoMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
public class ServiceController {

    private final CreateServiceCommandHandler createServiceCommandHandler;
    private final UpdateServiceCommandHandler updateServiceCommandHandler;
    private final DeleteServiceCommandHandler deleteServiceCommandHandler;
    private final GetServiceByIdQueryHandler getServiceByIdQueryHandler;
    private final GetAllServicesQueryHandler getAllServicesQueryHandler;
    private final ServiceDtoMapper serviceDtoMapper;

    @PostMapping("/services")
    public ResponseEntity<ServiceDto> createService(@RequestBody ServiceDto serviceDto) {
        try {
            CreateServiceCommand command = new CreateServiceCommand(
                    serviceDto.getName(),
                    serviceDto.getCost(),
                    serviceDto.getCostOfMaterials(),
                    serviceDto.getWorkTime()
            );
            Service service = createServiceCommandHandler.handle(command);
            return new ResponseEntity<>(serviceDtoMapper.toDto(service), HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.CONFLICT);
        }
    }

    @GetMapping("/services/{id}")
    public ResponseEntity<ServiceDto> getServiceById(@PathVariable Long id) {
        GetServiceByIdQuery query = new GetServiceByIdQuery(id);
        return getServiceByIdQueryHandler.handle(query)
                .map(serviceDtoMapper::toDto)
                .map(serviceDto -> new ResponseEntity<>(serviceDto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/services")
    public ResponseEntity<List<ServiceDto>> getAllServices() {
        GetAllServicesQuery query = new GetAllServicesQuery();
        List<ServiceDto> services = getAllServicesQueryHandler.handle(query).stream()
                .map(serviceDtoMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(services, HttpStatus.OK);
    }

    @PutMapping("/services/{id}")
    public ResponseEntity<ServiceDto> updateService(@PathVariable Long id, @RequestBody ServiceDto serviceDto) {
        try {
            UpdateServiceCommand command = new UpdateServiceCommand(
                    id,
                    serviceDto.getName(),
                    serviceDto.getCost(),
                    serviceDto.getCostOfMaterials(),
                    serviceDto.getWorkTime()
            );
            Service updatedService = updateServiceCommandHandler.handle(command);
            return new ResponseEntity<>(serviceDtoMapper.toDto(updatedService), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping("/services/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        try {
            DeleteServiceCommand command = new DeleteServiceCommand(id);
            deleteServiceCommandHandler.handle(command);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
