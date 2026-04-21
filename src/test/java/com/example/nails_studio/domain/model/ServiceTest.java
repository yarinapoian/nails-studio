package com.example.nails_studio.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {

    @Test
    void testServiceCreation() {
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);

        assertNotNull(service);
        assertEquals(1L, service.getId());
        assertEquals("Manicure", service.getName());
        assertEquals(25.0, service.getCost());
        assertEquals(5.0, service.getCostOfMaterials());
        assertEquals(60, service.getWorkTime());
    }

    @Test
    void testServiceSetters() {
        Service service = new Service(null, "Pedicure", 30.0, 7.0, 90);

        service.setId(2L);
        service.setName("Gel Nails");
        service.setCost(40.0);
        service.setCostOfMaterials(10.0);
        service.setWorkTime(120);

        assertEquals(2L, service.getId());
        assertEquals("Gel Nails", service.getName());
        assertEquals(40.0, service.getCost());
        assertEquals(10.0, service.getCostOfMaterials());
        assertEquals(120, service.getWorkTime());
    }
}
