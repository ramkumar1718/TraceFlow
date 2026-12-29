
package com.traceflow.incident.dto;

import jakarta.validation.constraints.NotBlank;

public class IncidentResolutionRequest {

    @NotBlank(message = "Corrective action is required")
    private String correctiveAction;

    public IncidentResolutionRequest() {
    }

    public String getCorrectiveAction() {
        return correctiveAction;
    }

    public void setCorrectiveAction(String correctiveAction) {
        this.correctiveAction = correctiveAction;
    }
}
