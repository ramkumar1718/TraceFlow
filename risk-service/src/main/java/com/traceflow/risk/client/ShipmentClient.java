package com.traceflow.risk.client;

import com.traceflow.risk.dto.ApiResponse;
import com.traceflow.risk.dto.ShipmentResponse;
import com.traceflow.risk.dto.TrackingEventResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "shipment-service",
        url = "http://localhost:8081"
)
public interface ShipmentClient {

    @GetMapping("/api/shipments/{id}")
    ApiResponse<ShipmentResponse> getShipmentById(
            @PathVariable("id") Long id
    );

    @GetMapping("/api/shipments/{shipmentId}/tracking")
    ApiResponse<List<TrackingEventResponse>> getTrackingHistory(
            @PathVariable("shipmentId") Long shipmentId
    );
}