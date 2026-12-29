
package com.traceflow.incident.dto;

import java.time.LocalDateTime;

public class RiskResponse {

    private Long id;
    private Long shipmentId;
    private Long trackingEventId;
    private String riskType;
    private String severity;
    private String description;
    private LocalDateTime detectedAt;

    public RiskResponse() {
    }

    public RiskResponse(Long id, Long shipmentId,
                        Long trackingEventId, String riskType,
                        String severity, String description,
                        LocalDateTime detectedAt) {

        this.id = id;
        this.shipmentId = shipmentId;
        this.trackingEventId = trackingEventId;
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

    public Long getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
    }

    public Long getTrackingEventId() {
        return trackingEventId;
    }

    public void setTrackingEventId(Long trackingEventId) {
        this.trackingEventId = trackingEventId;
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
