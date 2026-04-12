package com.example.nails_studio;

import com.example.nails_studio.controllers.requests.CreateAppointmentRequest;
import com.example.nails_studio.controllers.requests.UpdateAppointmentRequest;
import com.example.nails_studio.enums.AppointmentStatus;
import com.example.nails_studio.models.Appointment;
import com.example.nails_studio.models.Client;
import com.example.nails_studio.models.Service;
import com.example.nails_studio.repositories.AppointmentRepository;
import com.example.nails_studio.repositories.ClientRepository;
import com.example.nails_studio.repositories.ServiceRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase
public class AppointmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Client client;
    private Service service;

    @BeforeEach
    public void setUp() {
        appointmentRepository.deleteAll();
        clientRepository.deleteAll();
        serviceRepository.deleteAll();

        client = new Client();
        client.setFullName("Test Client");
        client.setPhoneNumber("1234567890");
        client.setEmail("test@example.com");
        client = clientRepository.save(client);

        service = new Service();
        service.setName("Test Service");
        service.setCost(100);
        service.setCostOfMaterials(20);
        service.setWorkTime(60);
        service = serviceRepository.save(service);
    }

    @Test
    public void testGetAllAppointments() throws Exception {
        Appointment appointment1 = new Appointment();
        appointment1.setClient(client);
        appointment1.setService(service);
        appointment1.setDateTime(LocalDateTime.now());
        appointment1.setStatus(AppointmentStatus.PLANNED);
        appointmentRepository.save(appointment1);

        Appointment appointment2 = new Appointment();
        appointment2.setClient(client);
        appointment2.setService(service);
        appointment2.setDateTime(LocalDateTime.now().plusDays(1));
        appointment2.setStatus(AppointmentStatus.PLANNED);
        appointmentRepository.save(appointment2);

        mockMvc.perform(get("/appointments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    public void testGetAppointmentById() throws Exception {
        Appointment appointment = new Appointment();
        appointment.setClient(client);
        appointment.setService(service);
        appointment.setDateTime(LocalDateTime.now());
        appointment.setStatus(AppointmentStatus.PLANNED);
        appointment = appointmentRepository.save(appointment);

        mockMvc.perform(get("/appointments/" + appointment.getAppointment_id()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PLANNED"));
    }

    @Test
    public void testGetAppointmentById_NotFound() throws Exception {
        mockMvc.perform(get("/appointments/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testCreateAppointment() throws Exception {
        CreateAppointmentRequest request = new CreateAppointmentRequest();
        request.setClient_id(client.getClient_id());
        request.setService_id(service.getService_id());
        request.setDateTime(LocalDateTime.now());
        request.setStatus(AppointmentStatus.PLANNED);

        mockMvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PLANNED"));
    }

    @Test
    public void testCreateAppointment_ClientNotFound() throws Exception {
        CreateAppointmentRequest request = new CreateAppointmentRequest();
        request.setClient_id(999L);
        request.setService_id(service.getService_id());
        request.setDateTime(LocalDateTime.now());
        request.setStatus(AppointmentStatus.PLANNED);

        mockMvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testCreateAppointment_ServiceNotFound() throws Exception {
        CreateAppointmentRequest request = new CreateAppointmentRequest();
        request.setClient_id(client.getClient_id());
        request.setService_id(999L);
        request.setDateTime(LocalDateTime.now());
        request.setStatus(AppointmentStatus.PLANNED);

        mockMvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testUpdateAppointment() throws Exception {
        Appointment appointment = new Appointment();
        appointment.setClient(client);
        appointment.setService(service);
        appointment.setDateTime(LocalDateTime.now());
        appointment.setStatus(AppointmentStatus.PLANNED);
        appointment = appointmentRepository.save(appointment);

        UpdateAppointmentRequest request = new UpdateAppointmentRequest();
        request.setClient_id(client.getClient_id());
        request.setService_id(service.getService_id());
        request.setDateTime(LocalDateTime.now().plusHours(1));
        request.setStatus(AppointmentStatus.COMPLETED);

        mockMvc.perform(put("/appointments/" + appointment.getAppointment_id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("COMPLETED"));
    }

    @Test
    public void testUpdateAppointment_NotFound() throws Exception {
        UpdateAppointmentRequest request = new UpdateAppointmentRequest();
        request.setClient_id(client.getClient_id());
        request.setService_id(service.getService_id());
        request.setDateTime(LocalDateTime.now().plusHours(1));
        request.setStatus(AppointmentStatus.COMPLETED);

        mockMvc.perform(put("/appointments/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }
}
