
package com.traceflow.incident.dto;

import jakarta.validation.constraints.NotBlank;

public class IncidentAssignmentRequest {

    @NotBlank(message = "Assigned employee name is required")
    private String assignedTo;

    public IncidentAssignmentRequest() {
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }
}
