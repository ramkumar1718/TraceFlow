
package com.traceflow.risk.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "shipment_risks")
public class ShipmentRisk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long shipmentId;

    @Column(nullable = false)
    private String riskType;

    @Column(nullable = false)
    private String severity;

    @Column(nullable = false)
    private String description;

    @Column(unique = true)
    private Long trackingEventId;

    @Column(nullable = false)
    private LocalDateTime detectedAt;

    public ShipmentRisk() {
    }

    public ShipmentRisk(Long shipmentId, String riskType,
                        String severity, String description,
                        LocalDateTime detectedAt) {
        this.shipmentId = shipmentId;
        this.riskType = riskType;
        this.severity = severity;
        this.description = description;
        this.detectedAt = detectedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTrackingEventId() {
        return trackingEventId;
    }

    public void setTrackingEventId(Long trackingEventId) {
        this.trackingEventId = trackingEventId;
    }

    public Long getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getRiskType() {
        return riskType;
    }

    public void setRiskType(String riskType) {
        this.riskType = riskType;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDetectedAt() {
        return detectedAt;
    }

    public void setDetectedAt(LocalDateTime detectedAt) {
        this.detectedAt = detectedAt;
    }
}
