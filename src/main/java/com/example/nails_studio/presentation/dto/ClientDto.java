package com.example.nails_studio.presentation.dto;

import lombok.Data;

@Data
public class ClientDto {
    private Long id;
    private String fullName;
    private String phoneNumber;
    private String email;
    private String note;
}
