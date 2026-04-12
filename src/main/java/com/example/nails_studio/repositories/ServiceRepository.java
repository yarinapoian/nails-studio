package com.example.nails_studio.repositories;

import com.example.nails_studio.models.Service;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Service, Long> {
}
