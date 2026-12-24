package com.traceflow.incident.client;

import com.traceflow.incident.dto.ApiResponse;
import com.traceflow.incident.dto.ShipmentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "shipment-service",
        url = "http://localhost:8081"
)
public interface ShipmentClient {

    @GetMapping("/api/shipments/{id}")
    ApiResponse<ShipmentResponse> getShipmentById(
            @PathVariable("id") Long id
    );
}