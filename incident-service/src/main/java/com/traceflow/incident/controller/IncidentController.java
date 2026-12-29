
package com.traceflow.incident.controller;

import com.traceflow.incident.dto.*;
import com.traceflow.incident.service.IncidentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<IncidentResponse>> createIncident(
            @Valid @RequestBody IncidentRequest request) {

        IncidentResponse incident =
                incidentService.createIncident(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        "Incident created successfully",
                        incident
                ));
    }

    // Retrieve all incidents
    @GetMapping
    public ResponseEntity<ApiResponse<List<IncidentResponse>>> getAllIncidents() {

        List<IncidentResponse> incidents =
                incidentService.getAllIncidents();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "All incidents retrieved successfully",
                        incidents
                )
        );
    }

    // Retrieve incident by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<IncidentResponse>> getIncidentById(
            @PathVariable Long id) {

        IncidentResponse incident =
                incidentService.getIncidentById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Incident retrieved successfully",
                        incident
                )
        );
    }

    // Retrieve incidents by shipment ID
    @GetMapping("/shipment/{shipmentId}")
    public ResponseEntity<ApiResponse<List<IncidentResponse>>> getIncidentsByShipmentId(
            @PathVariable Long shipmentId) {

        List<IncidentResponse> incidents =
                incidentService.getIncidentsByShipmentId(shipmentId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Shipment incidents retrieved successfully",
                        incidents
                )
        );
    }


    @PutMapping("/{id}/assign")
    public ResponseEntity<ApiResponse<IncidentResponse>> assignIncident(
            @PathVariable Long id,
            @Valid @RequestBody IncidentAssignmentRequest request) {

        IncidentResponse incident =
                incidentService.assignIncident(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Incident assigned successfully",
                        incident
                )
        );
    }


    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<IncidentResponse>> updateIncidentStatus(
            @PathVariable Long id,
            @Valid @RequestBody IncidentStatusRequest request) {

        IncidentResponse incident =
                incidentService.updateIncidentStatus(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Incident status updated successfully",
                        incident
                )
        );
    }


    @PutMapping("/{id}/resolve")
    public ResponseEntity<ApiResponse<IncidentResponse>> resolveIncident(
            @PathVariable Long id,
            @Valid @RequestBody IncidentResolutionRequest request) {

        IncidentResponse incident =
                incidentService.resolveIncident(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Incident resolved successfully",
                        incident
                )
        );
    }


    @GetMapping("/{id}/history")
    public ResponseEntity<ApiResponse<List<IncidentHistoryResponse>>> getIncidentHistory(
            @PathVariable Long id) {

        List<IncidentHistoryResponse> history =
                incidentService.getIncidentHistory(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Incident history retrieved successfully",
                        history
                )
        );
    }



}
