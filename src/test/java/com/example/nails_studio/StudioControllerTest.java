package com.example.nails_studio;

import com.example.nails_studio.models.Studio;
import com.example.nails_studio.repositories.StudioRepository;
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
public class StudioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudioRepository studioRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() {
        studioRepository.deleteAll();
    }

    @Test
    public void testGetAllStudios() throws Exception {
        Studio studio1 = new Studio();
        studio1.setAddress("Address 1");
        studio1.setWorkingHours("9-5");
        studio1.setPhoneNumber("1234567890");
        studioRepository.save(studio1);

        Studio studio2 = new Studio();
        studio2.setAddress("Address 2");
        studio2.setWorkingHours("10-6");
        studio2.setPhoneNumber("0987654321");
        studioRepository.save(studio2);

        mockMvc.perform(get("/studios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].address").value("Address 1"))
                .andExpect(jsonPath("$[1].address").value("Address 2"));
    }

    @Test
    public void testGetStudioById() throws Exception {
        Studio studio = new Studio();
        studio.setAddress("Test Address");
        studio.setWorkingHours("9-5");
        studio.setPhoneNumber("1234567890");
        studio = studioRepository.save(studio);

        mockMvc.perform(get("/studios/" + studio.getStudio_id()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.address").value("Test Address"));
    }

    @Test
    public void testGetStudioById_NotFound() throws Exception {
        mockMvc.perform(get("/studios/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testCreateStudio() throws Exception {
        Studio studio = new Studio();
        studio.setAddress("New Studio");
        studio.setWorkingHours("8-8");
        studio.setPhoneNumber("1122334455");

        mockMvc.perform(post("/studios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studio)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.address").value("New Studio"));
    }

    @Test
    public void testCreateStudio_InvalidPhoneNumber() throws Exception {
        Studio studio = new Studio();
        studio.setAddress("New Studio");
        studio.setWorkingHours("8-8");
        studio.setPhoneNumber("123");

        mockMvc.perform(post("/studios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studio)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    public void testUpdateStudio() throws Exception {
        Studio studio = new Studio();
        studio.setAddress("Original Address");
        studio.setWorkingHours("9-5");
        studio.setPhoneNumber("1234567890");
        studio = studioRepository.save(studio);

        Studio updatedStudio = new Studio();
        updatedStudio.setAddress("Updated Address");
        updatedStudio.setWorkingHours("10-7");
        updatedStudio.setPhoneNumber("0987654321");

        mockMvc.perform(put("/studios/" + studio.getStudio_id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedStudio)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.address").value("Updated Address"))
                .andExpect(jsonPath("$.workingHours").value("10-7"));
    }

    @Test
    public void testUpdateStudio_NotFound() throws Exception {
        Studio updatedStudio = new Studio();
        updatedStudio.setAddress("Updated Address");
        updatedStudio.setWorkingHours("10-7");
        updatedStudio.setPhoneNumber("0987654321");

        mockMvc.perform(put("/studios/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedStudio)))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testUpdateStudio_InvalidPhoneNumber() throws Exception {
        Studio studio = new Studio();
        studio.setAddress("Original Address");
        studio.setWorkingHours("9-5");
        studio.setPhoneNumber("1234567890");
        studio = studioRepository.save(studio);

        Studio updatedStudio = new Studio();
        updatedStudio.setAddress("Updated Address");
        updatedStudio.setWorkingHours("10-7");
        updatedStudio.setPhoneNumber("123");

        mockMvc.perform(put("/studios/" + studio.getStudio_id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedStudio)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    public void testDeleteStudio() throws Exception {
        Studio studio = new Studio();
        studio.setAddress("Test Address");
        studio.setWorkingHours("9-5");
        studio.setPhoneNumber("1234567890");
        studio = studioRepository.save(studio);

        mockMvc.perform(delete("/studios/" + studio.getStudio_id()))
                .andExpect(status().isOk());
    }

    @Test
    public void testDeleteStudio_NotFound() throws Exception {
        mockMvc.perform(delete("/studios/999"))
                .andExpect(status().isNotFound());
    }
}
