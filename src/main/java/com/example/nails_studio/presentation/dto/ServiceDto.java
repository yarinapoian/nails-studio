package com.example.nails_studio.presentation.dto;

import lombok.Data;

@Data
public class ServiceDto {
    private Long id;
    private String name;
    private double cost;
    private double costOfMaterials;
    private int workTime;
}
