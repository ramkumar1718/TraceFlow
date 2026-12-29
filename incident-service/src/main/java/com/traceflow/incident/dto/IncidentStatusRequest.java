
package com.traceflow.incident.dto;

import jakarta.validation.constraints.NotBlank;

public class IncidentStatusRequest {

    @NotBlank(message = "Incident status is required")
    private String status;

    public IncidentStatusRequest() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
