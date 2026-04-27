package com.example.nails_studio.application.command.services;

public class UpdateServiceCommand {
    private Long id;
    private String name;
    private double cost;
    private double costOfMaterials;
    private int workTime;

    public UpdateServiceCommand(Long id, String name, double cost, double costOfMaterials, int workTime) {
        this.id = id;
        this.name = name;
        this.cost = cost;
        this.costOfMaterials = costOfMaterials;
        this.workTime = workTime;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public double getCostOfMaterials() {
        return costOfMaterials;
    }

    public int getWorkTime() {
        return workTime;
    }
}
