package com.traceflow.shipment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TrackingEventRequest {

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Temperature is required")
    private Double temperature;

    @NotBlank(message = "Description is required")
    private String description;

    public TrackingEventRequest() {
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}