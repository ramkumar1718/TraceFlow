
package com.traceflow.shipment.dto;

import jakarta.validation.constraints.NotBlank;

public class ShipmentStatusRequest {

    @NotBlank(message = "Shipment status is required")
    private String status;

    public ShipmentStatusRequest() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
