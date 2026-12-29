package com.traceflow.shipment.dto;

import java.time.LocalDate;

public class ShipmentResponse {

    private Long id;
    private String trackingNumber;
    private String origin;
    private String destination;
    private String status;
    private Double minTemperature;
    private Double maxTemperature;
    private LocalDate expectedDeliveryDate;

    public ShipmentResponse() {
    }

    public ShipmentResponse(
            Long id,
            String trackingNumber,
            String origin,
            String destination,
            String status,
            LocalDate expectedDeliveryDate,
            Double minTemperature,
            Double maxTemperature) {

        this.id = id;
        this.trackingNumber = trackingNumber;
        this.origin = origin;
        this.destination = destination;
        this.status = status;
        this.expectedDeliveryDate = expectedDeliveryDate;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public Double getMinTemperature() {
        return minTemperature;
    }

    public void setMinTemperature(Double minTemperature) {
        this.minTemperature = minTemperature;
    }

    public Double getMaxTemperature() {
        return maxTemperature;
    }

    public void setMaxTemperature(Double maxTemperature) {
        this.maxTemperature = maxTemperature;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getStatus() {
        return status;
    }



    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getExpectedDeliveryDate() {
        return expectedDeliveryDate;
    }

    public void setExpectedDeliveryDate(LocalDate expectedDeliveryDate) {
        this.expectedDeliveryDate = expectedDeliveryDate;
    }
}