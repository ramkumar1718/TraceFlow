package com.traceflow.shipment.dto;

import java.time.LocalDateTime;

public class TrackingEventResponse {

    private Long id;
    private Long shipmentId;
    private String location;
    private Double temperature;
    private String description;
    private LocalDateTime eventTime;

    public TrackingEventResponse() {
    }

    public TrackingEventResponse(
            Long id,
            Long shipmentId,
            String location,
            Double temperature,
            String description,
            LocalDateTime eventTime) {

        this.id = id;
        this.shipmentId = shipmentId;
        this.location = location;
        this.temperature = temperature;
        this.description = description;
        this.eventTime = eventTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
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

    public LocalDateTime getEventTime() {
        return eventTime;
    }

    public void setEventTime(LocalDateTime eventTime) {
        this.eventTime = eventTime;
    }
}