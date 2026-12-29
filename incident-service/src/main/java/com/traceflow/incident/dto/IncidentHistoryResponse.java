
package com.traceflow.incident.dto;

import java.time.LocalDateTime;

public class IncidentHistoryResponse {

    private Long id;
    private Long incidentId;
    private String action;
    private String details;
    private LocalDateTime performedAt;

    public IncidentHistoryResponse() {
    }

    public IncidentHistoryResponse(
            Long id,
            Long incidentId,
            String action,
            String details,
            LocalDateTime performedAt) {

        this.id = id;
        this.incidentId = incidentId;
        this.action = action;
        this.details = details;
        this.performedAt = performedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(Long incidentId) {
        this.incidentId = incidentId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public LocalDateTime getPerformedAt() {
        return performedAt;
    }

    public void setPerformedAt(LocalDateTime performedAt) {
        this.performedAt = performedAt;
    }
}
