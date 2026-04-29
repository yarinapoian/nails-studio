package com.example.nails_studio.modules.appointment.contracts;

public class ServiceDto {
    private Long id;
    private String name;
    private Double price;
    private Integer duration;

    public ServiceDto(Long id, String name, Double price, Integer duration) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.duration = duration;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public Integer getDuration() {
        return duration;
    }
}

