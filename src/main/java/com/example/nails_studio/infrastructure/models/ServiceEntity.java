package com.example.nails_studio.infrastructure.models;

import jakarta.persistence.*;

@Entity
@Table(name = "services")
public class ServiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long service_id;
    private String name;
    private double cost;
    private double costOfMaterials;
    private int workTime;

    public Long getService_id() {
        return this.service_id;
    }
    public void setService_id(Long newService_id) {
        this.service_id = newService_id;
    }

    public String getName() {
        return this.name;
    }
    public void setName(String newName) {
        this.name = newName;
    }

    public double getCost() {
        return this.cost;
    }
    public void setCost(double newCost) {
        this.cost = newCost;
    }

    public double getCostOfMaterials() {
        return this.costOfMaterials;
    }
    public void setCostOfMaterials(double newCostOfMaterials) {
        this.costOfMaterials = newCostOfMaterials;
    }

    public int getWorkTime() {
        return this.workTime;
    }
    public void setWorkTime(int newWorkTime) {
        this.workTime = newWorkTime;
    }

    public ServiceEntity() {}
}
