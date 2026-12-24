package com.traceflow.shipment.controller;

import com.traceflow.shipment.dto.ApiResponse;
import com.traceflow.shipment.dto.TrackingEventRequest;
import com.traceflow.shipment.dto.TrackingEventResponse;
import com.traceflow.shipment.service.TrackingEventService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments/{shipmentId}/tracking")
public class TrackingEventController {

    private final TrackingEventService trackingEventService;

    public TrackingEventController(
            TrackingEventService trackingEventService) {

        this.trackingEventService = trackingEventService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TrackingEventResponse>>
    createTrackingEvent(
            @PathVariable Long shipmentId,
            @Valid @RequestBody TrackingEventRequest request) {

        TrackingEventResponse response =
                trackingEventService.createTrackingEvent(
                        shipmentId, request
                );

        ApiResponse<TrackingEventResponse> apiResponse =
                new ApiResponse<>(
                        "Tracking event recorded successfully",
                        response
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(apiResponse);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TrackingEventResponse>>>
    getTrackingHistory(
            @PathVariable Long shipmentId) {

        List<TrackingEventResponse> events =
                trackingEventService.getTrackingHistory(shipmentId);

        ApiResponse<List<TrackingEventResponse>> apiResponse =
                new ApiResponse<>(
                        "Tracking history retrieved successfully",
                        events
                );

        return ResponseEntity.ok(apiResponse);
    }
}