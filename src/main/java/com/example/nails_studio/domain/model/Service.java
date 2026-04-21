package com.example.nails_studio.domain.model;

public class Service {
    private Long id;
    private String name;
    private double cost;
    private double costOfMaterials;
    private int workTime;

    public Service(Long id, String name, double cost, double costOfMaterials, int workTime) {
        this.id = id;
        this.name = name;
        this.cost = cost;
        this.costOfMaterials = costOfMaterials;
        this.workTime = workTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getCostOfMaterials() {
        return costOfMaterials;
    }

    public void setCostOfMaterials(double costOfMaterials) {
        this.costOfMaterials = costOfMaterials;
    }

    public int getWorkTime() {
        return workTime;
    }

    public void setWorkTime(int workTime) {
        this.workTime = workTime;
    }
}
