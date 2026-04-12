package com.example.nails_studio.controllers;

import com.example.nails_studio.controllers.requests.CreateAppointmentRequest;
import com.example.nails_studio.controllers.requests.UpdateAppointmentRequest;
import com.example.nails_studio.models.Appointment;
import com.example.nails_studio.models.Client;
import com.example.nails_studio.models.Service;
import com.example.nails_studio.repositories.AppointmentRepository;
import com.example.nails_studio.repositories.ClientRepository;
import com.example.nails_studio.repositories.ServiceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class AppointmentController {
    private final AppointmentRepository appointmentRepository;
    private final ClientRepository clientRepository;
    private final ServiceRepository serviceRepository;

    public AppointmentController(AppointmentRepository appointmentRepository, ClientRepository clientRepository, ServiceRepository serviceRepository) {
        this.appointmentRepository = appointmentRepository;
        this.clientRepository = clientRepository;
        this.serviceRepository = serviceRepository;
    }

    @GetMapping("/appointments")
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @GetMapping("/appointments/{id}")
    public Appointment getAppointmentById(@PathVariable("id") Long id) {
        return appointmentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "візиту не виявлено)"));
    }

    @PostMapping("/appointments")
    public Appointment postCreateAppointment(@RequestBody CreateAppointmentRequest request) {
        Appointment appointmentToCreate = new Appointment();

        Client client = clientRepository.findById(request.getClient_id()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "клієнта не виявлено)"));
        appointmentToCreate.setClient(client);

        Service service = serviceRepository.findById(request.getService_id()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "сервісу не виявлено)"));
        appointmentToCreate.setService(service);

        appointmentToCreate.setResponse(request.getResponse());
        appointmentToCreate.setStatus(request.getStatus());
        appointmentToCreate.setDateTime(request.getDateTime());

        appointmentRepository.save(appointmentToCreate);

        return appointmentToCreate;
    }

    @PutMapping("/appointments/{id}")
    public Appointment putUpdateAppointment(@RequestBody UpdateAppointmentRequest request, @PathVariable("id") Long id) {
        Appointment appointmentToUpdate = appointmentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "клієнта не виявлено)"));

        Client client = clientRepository.findById(request.getClient_id()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "клієнта не виявлено)"));
        appointmentToUpdate.setClient(client);

        Service service = serviceRepository.findById(request.getService_id()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "сервісу не виявлено)"));
        appointmentToUpdate.setService(service);

        appointmentToUpdate.setResponse(request.getResponse());
        appointmentToUpdate.setStatus(request.getStatus());
        appointmentToUpdate.setDateTime(request.getDateTime());

        appointmentRepository.save(appointmentToUpdate);

        return appointmentToUpdate;
    }
}
