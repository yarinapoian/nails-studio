package com.example.nails_studio.presentation.dto;

import com.example.nails_studio.domain.enums.AppointmentStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AppointmentDto {
    private Long id;
    private Long clientId;
    private Long serviceId;
    private LocalDateTime dateTime;
    private String response;
    private AppointmentStatus status;
}
