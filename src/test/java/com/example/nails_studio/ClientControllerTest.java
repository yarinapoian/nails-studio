package com.example.nails_studio;

import com.example.nails_studio.models.Client;
import com.example.nails_studio.repositories.AppointmentRepository;
import com.example.nails_studio.repositories.ClientRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase
public class ClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() {
        appointmentRepository.deleteAll();
        clientRepository.deleteAll();
    }

    @Test
    public void testGetAllClients() throws Exception {
        Client client1 = new Client();
        client1.setFullName("Test Client 1");
        client1.setPhoneNumber("1234567890");
        client1.setEmail("test1@example.com");
        clientRepository.save(client1);

        Client client2 = new Client();
        client2.setFullName("Test Client 2");
        client2.setPhoneNumber("0987654321");
        client2.setEmail("test2@example.com");
        clientRepository.save(client2);

        mockMvc.perform(get("/clients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].fullName").value("Test Client 1"))
                .andExpect(jsonPath("$[1].fullName").value("Test Client 2"));
    }

    @Test
    public void testGetClientById() throws Exception {
        Client client = new Client();
        client.setFullName("Test Client");
        client.setPhoneNumber("1234567890");
        client.setEmail("test@example.com");
        client = clientRepository.save(client);

        mockMvc.perform(get("/clients/" + client.getClient_id()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Test Client"));
    }

    @Test
    public void testGetClientById_NotFound() throws Exception {
        mockMvc.perform(get("/clients/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testCreateClient() throws Exception {
        Client client = new Client();
        client.setFullName("New Client");
        client.setPhoneNumber("1122334455");
        client.setEmail("new@example.com");

        mockMvc.perform(post("/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(client)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("New Client"));
    }

    @Test
    public void testCreateClient_InvalidPhoneNumber() throws Exception {
        Client client = new Client();
        client.setFullName("New Client");
        client.setPhoneNumber("123");
        client.setEmail("new@example.com");

        mockMvc.perform(post("/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(client)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    public void testCreateClient_InvalidEmail() throws Exception {
        Client client = new Client();
        client.setFullName("New Client");
        client.setPhoneNumber("1122334455");
        client.setEmail("invalid-email");

        mockMvc.perform(post("/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(client)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    public void testCreateClient_PhoneNumberConflict() throws Exception {
        Client existingClient = new Client();
        existingClient.setFullName("Existing Client");
        existingClient.setPhoneNumber("1122334455");
        existingClient.setEmail("existing@example.com");
        clientRepository.save(existingClient);

        Client newClient = new Client();
        newClient.setFullName("New Client");
        newClient.setPhoneNumber("1122334455");
        newClient.setEmail("new@example.com");

        mockMvc.perform(post("/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newClient)))
                .andExpect(status().isConflict());
    }

    @Test
    public void testUpdateClient() throws Exception {
        Client client = new Client();
        client.setFullName("Original Name");
        client.setPhoneNumber("1234567890");
        client.setEmail("original@example.com");
        client = clientRepository.save(client);

        Client updatedClient = new Client();
        updatedClient.setFullName("Updated Name");
        updatedClient.setPhoneNumber("0987654321");
        updatedClient.setEmail("updated@example.com");

        mockMvc.perform(put("/clients/" + client.getClient_id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedClient)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Updated Name"))
                .andExpect(jsonPath("$.phoneNumber").value("0987654321"));
    }

    @Test
    public void testUpdateClient_NotFound() throws Exception {
        Client updatedClient = new Client();
        updatedClient.setFullName("Updated Name");
        updatedClient.setPhoneNumber("0987654321");
        updatedClient.setEmail("updated@example.com");

        mockMvc.perform(put("/clients/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedClient)))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testUpdateClient_InvalidPhoneNumber() throws Exception {
        Client client = new Client();
        client.setFullName("Original Name");
        client.setPhoneNumber("1234567890");
        client.setEmail("original@example.com");
        client = clientRepository.save(client);

        Client updatedClient = new Client();
        updatedClient.setFullName("Updated Name");
        updatedClient.setPhoneNumber("123");
        updatedClient.setEmail("updated@example.com");

        mockMvc.perform(put("/clients/" + client.getClient_id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedClient)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    public void testUpdateClient_InvalidEmail() throws Exception {
        Client client = new Client();
        client.setFullName("Original Name");
        client.setPhoneNumber("1234567890");
        client.setEmail("original@example.com");
        client = clientRepository.save(client);

        Client updatedClient = new Client();
        updatedClient.setFullName("Updated Name");
        updatedClient.setPhoneNumber("0987654321");
        updatedClient.setEmail("invalid-email");

        mockMvc.perform(put("/clients/" + client.getClient_id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedClient)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    public void testUpdateClient_PhoneNumberConflict() throws Exception {
        Client client1 = new Client();
        client1.setFullName("Client 1");
        client1.setPhoneNumber("1111111111");
        client1.setEmail("client1@example.com");
        clientRepository.save(client1);

        Client client2 = new Client();
        client2.setFullName("Client 2");
        client2.setPhoneNumber("2222222222");
        client2.setEmail("client2@example.com");
        client2 = clientRepository.save(client2);

        Client updatedClient = new Client();
        updatedClient.setFullName("Updated Name");
        updatedClient.setPhoneNumber("1111111111"); // Phone number of client1
        updatedClient.setEmail("updated@example.com");

        mockMvc.perform(put("/clients/" + client2.getClient_id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedClient)))
                .andExpect(status().isConflict());
    }

    @Test
    public void testDeleteClient() throws Exception {
        Client client = new Client();
        client.setFullName("Test Client");
        client.setPhoneNumber("1234567890");
        client.setEmail("test@example.com");
        client = clientRepository.save(client);

        mockMvc.perform(delete("/clients/" + client.getClient_id()))
                .andExpect(status().isOk());
    }

    @Test
    public void testDeleteClient_NotFound() throws Exception {
        mockMvc.perform(delete("/clients/999"))
                .andExpect(status().isNotFound());
    }
}
