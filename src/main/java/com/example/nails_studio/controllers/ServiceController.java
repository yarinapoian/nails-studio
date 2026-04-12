package com.example.nails_studio.controllers;

import com.example.nails_studio.controllers.requests.CreateServiceRequest;
import com.example.nails_studio.controllers.requests.UpdateServiceRequest;
import com.example.nails_studio.models.Appointment;
import com.example.nails_studio.models.Service;
import com.example.nails_studio.repositories.ServiceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class ServiceController {
    private final ServiceRepository serviceRepository;
    public ServiceController(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    @GetMapping("/services")
    public List<Service> getAllServices() {
        return serviceRepository.findAll();
    }

    @GetMapping("/services/{id}")
    public Service getServiceById(@PathVariable("id") Long id) {
        return serviceRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "сервіса не виявлено)"));
    }

    @PostMapping("/services")
    public Service postCreateService(@RequestBody CreateServiceRequest request) {
        request.validate();
        Service serviceToCreate = new Service();
        serviceToCreate.setName(request.getName());
        serviceToCreate.setCost(request.getCost());
        serviceToCreate.setCostOfMaterials(request.getCostOfMaterials());
        serviceToCreate.setWorkTime(request.getWorkTime());

        serviceRepository.save(serviceToCreate);
        return serviceToCreate;
    }

    @PutMapping("/services/{id}")
    public Service putUpdateService(@RequestBody UpdateServiceRequest request, @PathVariable("id") Long id) {
        request.validate();
        Service serviceToUpdate = serviceRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "сервіса не виявлено)"));
        serviceToUpdate.setName(request.getName());
        serviceToUpdate.setCost(request.getCost());
        serviceToUpdate.setCostOfMaterials(request.getCostOfMaterials());
        serviceToUpdate.setWorkTime(request.getWorkTime());

        serviceRepository.save(serviceToUpdate);
        return serviceToUpdate;
    }

    @DeleteMapping("/services/{id}")
    public ResponseEntity<?> deleteService(@PathVariable("id") Long id) {
        if(! serviceRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "сервіса не виявлено)");
        }
        serviceRepository.deleteById(id);

        return ResponseEntity.ok("Cервіс успішно видалено");
    }
}
