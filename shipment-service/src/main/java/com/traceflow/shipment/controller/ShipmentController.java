
package com.traceflow.shipment.controller;

import com.traceflow.shipment.dto.ApiResponse;
import com.traceflow.shipment.dto.ShipmentRequest;
import com.traceflow.shipment.dto.ShipmentResponse;
import com.traceflow.shipment.dto.ShipmentStatusRequest;
import com.traceflow.shipment.service.ShipmentService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    private final ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    // Create shipment
    @PostMapping
    public ResponseEntity<ApiResponse<ShipmentResponse>> createShipment(
            @Valid @RequestBody ShipmentRequest request) {

        ShipmentResponse response =
                shipmentService.createShipment(request);

        ApiResponse<ShipmentResponse> apiResponse =
                new ApiResponse<>(
                        "Shipment created successfully",
                        response
                );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(apiResponse);
    }

    // Get all shipments
    @GetMapping
    public ResponseEntity<ApiResponse<List<ShipmentResponse>>> getAllShipments() {

        List<ShipmentResponse> shipments =
                shipmentService.getAllShipments();

        ApiResponse<List<ShipmentResponse>> apiResponse =
                new ApiResponse<>(
                        "Shipments retrieved successfully",
                        shipments
                );

        return ResponseEntity.ok(apiResponse);
    }

    // Get shipment by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ShipmentResponse>> getShipmentById(
            @PathVariable Long id) {

        ShipmentResponse shipment =
                shipmentService.getShipmentById(id);

        ApiResponse<ShipmentResponse> apiResponse =
                new ApiResponse<>(
                        "Shipment retrieved successfully",
                        shipment
                );

        return ResponseEntity.ok(apiResponse);
    }

    // Update shipment
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ShipmentResponse>> updateShipment(
            @PathVariable Long id,
            @Valid @RequestBody ShipmentRequest request) {

        ShipmentResponse shipment =
                shipmentService.updateShipment(id, request);

        ApiResponse<ShipmentResponse> apiResponse =
                new ApiResponse<>(
                        "Shipment updated successfully",
                        shipment
                );

        return ResponseEntity.ok(apiResponse);
    }

    // Update shipment status
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<ShipmentResponse>> updateShipmentStatus(
            @PathVariable Long id,
            @Valid @RequestBody ShipmentStatusRequest request) {

        ShipmentResponse shipment =
                shipmentService.updateShipmentStatus(id, request);

        ApiResponse<ShipmentResponse> apiResponse =
                new ApiResponse<>(
                        "Shipment status updated successfully",
                        shipment
                );

        return ResponseEntity.ok(apiResponse);
    }
}
