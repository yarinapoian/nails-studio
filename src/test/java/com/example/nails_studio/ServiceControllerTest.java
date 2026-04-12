package com.example.nails_studio;

import com.example.nails_studio.models.Service;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase
public class ServiceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() {
        serviceRepository.deleteAll();
    }

    @Test
    public void testGetAllServices() throws Exception {
        Service service1 = new Service();
        service1.setName("Service 1");
        service1.setCost(100);
        service1.setCostOfMaterials(20);
        service1.setWorkTime(60);
        serviceRepository.save(service1);

        Service service2 = new Service();
        service2.setName("Service 2");
        service2.setCost(150);
        service2.setCostOfMaterials(30);
        service2.setWorkTime(90);
        serviceRepository.save(service2);

        mockMvc.perform(get("/services"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Service 1"))
                .andExpect(jsonPath("$[1].name").value("Service 2"));
    }

    @Test
    public void testGetServiceById() throws Exception {
        Service service = new Service();
        service.setName("Test Service");
        service.setCost(100);
        service.setCostOfMaterials(20);
        service.setWorkTime(60);
        service = serviceRepository.save(service);

        mockMvc.perform(get("/services/" + service.getService_id()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Service"));
    }

    @Test
    public void testGetServiceById_NotFound() throws Exception {
        mockMvc.perform(get("/services/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testCreateService() throws Exception {
        Service service = new Service();
        service.setName("New Service");
        service.setCost(200);
        service.setCostOfMaterials(50);
        service.setWorkTime(120);

        mockMvc.perform(post("/services")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(service)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("New Service"));
    }

    @Test
    public void testCreateService_Unprofitable() throws Exception {
        Service service = new Service();
        service.setName("Unprofitable Service");
        service.setCost(50);
        service.setCostOfMaterials(100);
        service.setWorkTime(60);

        mockMvc.perform(post("/services")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(service)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    public void testCreateService_ZeroWorkTime() throws Exception {
        Service service = new Service();
        service.setName("Zero Work Time Service");
        service.setCost(100);
        service.setCostOfMaterials(50);
        service.setWorkTime(0);

        mockMvc.perform(post("/services")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(service)))
                .andExpect(status().isUnprocessableEntity());
    }
    
    @Test
    public void testCreateService_NegativeCost() throws Exception {
        Service service = new Service();
        service.setName("Negative Cost Service");
        service.setCost(-100);
        service.setCostOfMaterials(50);
        service.setWorkTime(60);

        mockMvc.perform(post("/services")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(service)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    public void testUpdateService() throws Exception {
        Service service = new Service();
        service.setName("Original Service");
        service.setCost(100);
        service.setCostOfMaterials(20);
        service.setWorkTime(60);
        service = serviceRepository.save(service);

        Service updatedService = new Service();
        updatedService.setName("Updated Service");
        updatedService.setCost(150);
        updatedService.setCostOfMaterials(30);
        updatedService.setWorkTime(90);

        mockMvc.perform(put("/services/" + service.getService_id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedService)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Service"))
                .andExpect(jsonPath("$.cost").value(150));
    }

    @Test
    public void testUpdateService_NotFound() throws Exception {
        Service updatedService = new Service();
        updatedService.setName("Updated Service");
        updatedService.setCost(150);
        updatedService.setCostOfMaterials(30);
        updatedService.setWorkTime(90);

        mockMvc.perform(put("/services/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedService)))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testUpdateService_Unprofitable() throws Exception {
        Service service = new Service();
        service.setName("Original Service");
        service.setCost(100);
        service.setCostOfMaterials(20);
        service.setWorkTime(60);
        service = serviceRepository.save(service);

        Service updatedService = new Service();
        updatedService.setName("Updated Service");
        updatedService.setCost(50);
        updatedService.setCostOfMaterials(100);
        updatedService.setWorkTime(90);

        mockMvc.perform(put("/services/" + service.getService_id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedService)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    public void testDeleteService() throws Exception {
        Service service = new Service();
        service.setName("Test Service");
        service.setCost(100);
        service.setCostOfMaterials(20);
        service.setWorkTime(60);
        service = serviceRepository.save(service);

        mockMvc.perform(delete("/services/" + service.getService_id()))
                .andExpect(status().isOk());
    }

    @Test
    public void testDeleteService_NotFound() throws Exception {
        mockMvc.perform(delete("/services/999"))
                .andExpect(status().isNotFound());
    }
}
