package com.example.nails_studio.controllers.requests;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class CreateServiceRequest {
    private String name;
    private double cost;
    private double costOfMaterials;
    private int workTime;

    public void validate() {
        if(this.cost<this.costOfMaterials) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "неприбутковий сервіс");
        }
        if(this.workTime <= 0) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "час виконання процедури не може дорівннювати 0");
        }
        if(this.cost < 0 || this.costOfMaterials < 0) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "ціна не може бути від'ємною");
        }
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
}
