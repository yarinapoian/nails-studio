package com.example.nails_studio.domain.factory;

import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.domain.repository.ClientRepository;
import com.example.nails_studio.domain.repository.UserRepository;
import com.example.nails_studio.domain.enums.AppointmentStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DomainFactory {

    protected final ClientRepository clientRepository;
    protected final UserRepository userRepository;

    public DomainFactory(ClientRepository clientRepository, UserRepository userRepository) {
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
    }

    public Client createClient(Long id, String fullName, String phoneNumber, String email, String note) {
        if (email == null || !email.contains("@")) {
            throw new DomainException("Invalid email address");
        }
        if (clientRepository.findByEmail(email).isPresent()) {
            throw new DomainException("Email already exists");
        }
        return new Client(id, fullName, phoneNumber, email, note);
    }

    public Service createService(Long id, String name, double cost, double costOfMaterials, int workTime) {
        if (name == null || name.trim().isEmpty()) {
            throw new DomainException("Service name cannot be empty");
        }
        if (cost < 0 || costOfMaterials < 0 || workTime <= 0) {
            throw new DomainException("Invalid service parameters");
        }
        return new Service(id, name, cost, costOfMaterials, workTime);
    }

    public Appointment createAppointment(Long id, Client client, Service service, LocalDateTime dateTime, String response, AppointmentStatus status) {
        if (dateTime.isBefore(LocalDateTime.now())) {
            throw new DomainException("Cannot create an appointment in the past");
        }
        return new Appointment(id, client, service, dateTime, response, status);
    }

    public Studio createStudio(Long id, String address, String workingHours, String phoneNumber) {
        if (address == null || address.trim().isEmpty()) {
            throw new DomainException("Studio address cannot be empty");
        }
        return new Studio(id, address, workingHours, phoneNumber);
    }

    public User createUser(Long id, String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            throw new DomainException("Username cannot be empty");
        }
        if (userRepository.findByUsername(username).isPresent()) {
            throw new DomainException("Username already exists");
        }
        if (password == null || password.length() < 6) {
            throw new DomainException("Password must be at least 6 characters long");
        }
        return new User(id, username, password);
    }
}
