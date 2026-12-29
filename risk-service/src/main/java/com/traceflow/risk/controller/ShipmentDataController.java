package com.traceflow.risk.controller;

import com.traceflow.risk.dto.ApiResponse;
import com.traceflow.risk.dto.ShipmentResponse;
import com.traceflow.risk.dto.TrackingEventResponse;
import com.traceflow.risk.service.ShipmentDataService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/risks/test/shipments")
public class ShipmentDataController {

    private final ShipmentDataService shipmentDataService;

    public ShipmentDataController(
            ShipmentDataService shipmentDataService) {
        this.shipmentDataService = shipmentDataService;
    }

    @GetMapping("/{shipmentId}")
    public ApiResponse<ShipmentResponse> getShipment(
            @PathVariable Long shipmentId) {

        ShipmentResponse shipment =
                shipmentDataService.getShipmentById(shipmentId);

        return new ApiResponse<>(
                "Shipment data retrieved through Feign successfully",
                shipment
        );
    }

    @GetMapping("/{shipmentId}/tracking")
    public ApiResponse<List<TrackingEventResponse>> getTrackingHistory(
            @PathVariable Long shipmentId) {

        List<TrackingEventResponse> events =
                shipmentDataService.getTrackingHistory(shipmentId);

        return new ApiResponse<>(
                "Tracking history retrieved through Feign successfully",
                events
        );
    }
}