
package com.traceflow.incident.service;

import com.traceflow.incident.client.RiskClient;

import com.traceflow.incident.dto.*;

import com.traceflow.incident.entity.Incident;
import com.traceflow.incident.entity.IncidentHistory;

import com.traceflow.incident.exception.IncidentAlreadyExistsException;
import com.traceflow.incident.exception.IncidentNotFoundException;
import com.traceflow.incident.exception.RiskNotFoundException;

import com.traceflow.incident.repository.IncidentRepository;
import com.traceflow.incident.repository.IncidentHistoryRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final RiskClient riskClient;
    private final IncidentHistoryRepository incidentHistoryRepository;

    public IncidentService(
            IncidentRepository incidentRepository,
            RiskClient riskClient,
            IncidentHistoryRepository incidentHistoryRepository) {

        this.incidentRepository = incidentRepository;
        this.riskClient = riskClient;
        this.incidentHistoryRepository = incidentHistoryRepository;
    }

    // Convert Incident entity into IncidentResponse DTO
    private IncidentResponse mapToResponse(Incident incident) {

        return new IncidentResponse(
                incident.getId(),
                incident.getShipmentId(),
                incident.getRiskId(),
                incident.getTitle(),
                incident.getDescription(),
                incident.getPriority(),
                incident.getStatus(),
                incident.getAssignedTo(),
                incident.getCreatedAt(),
                incident.getUpdatedAt(),
                incident.getResolvedAt(),
                incident.getCorrectiveAction()
        );
    }

    // Determine incident priority from risk severity
    private String determinePriority(String severity) {

        if (severity == null) {
            throw new IllegalArgumentException(
                    "Risk severity cannot be null"
            );
        }

        return switch (severity.toUpperCase()) {
            case "HIGH" -> "HIGH";
            case "MEDIUM" -> "MEDIUM";
            case "LOW" -> "LOW";
            default -> throw new IllegalArgumentException(
                    "Invalid risk severity: " + severity
            );
        };
    }

    // Reusable method to record incident history
    private void recordHistory(
            Long incidentId,
            String action,
            String details) {

        IncidentHistory history = new IncidentHistory();

        history.setIncidentId(incidentId);
        history.setAction(action);
        history.setDetails(details);
        history.setPerformedAt(LocalDateTime.now());

        incidentHistoryRepository.save(history);
    }

    // Create an incident from an existing shipment risk
    @Transactional
    public IncidentResponse createIncident(IncidentRequest request) {

        // Step 1: Retrieve risks belonging to the shipment
        ApiResponse<List<RiskResponse>> riskApiResponse =
                riskClient.getRisksByShipmentId(request.getShipmentId());

        if (riskApiResponse == null ||
                riskApiResponse.getData() == null) {

            throw new IllegalStateException(
                    "Unable to retrieve risks from Risk Service"
            );
        }

        // Step 2: Find the requested risk
        RiskResponse risk = riskApiResponse.getData()
                .stream()
                .filter(r -> r.getId().equals(request.getRiskId()))
                .findFirst()
                .orElseThrow(() -> new RiskNotFoundException(
                        "Risk not found for the given shipment"
                ));

        // Step 3: Prevent duplicate incident creation
        if (incidentRepository.existsByRiskId(request.getRiskId())) {

            throw new IncidentAlreadyExistsException(
                    "An incident already exists for this risk"
            );
        }

        // Step 4: Determine priority
        String priority = determinePriority(risk.getSeverity());

        // Step 5: Create incident entity
        Incident incident = new Incident();

        incident.setShipmentId(risk.getShipmentId());
        incident.setRiskId(risk.getId());

        incident.setTitle(
                risk.getRiskType() + " risk detected"
        );

        incident.setDescription(risk.getDescription());
        incident.setPriority(priority);
        incident.setStatus("OPEN");

        LocalDateTime now = LocalDateTime.now();

        incident.setCreatedAt(now);
        incident.setUpdatedAt(now);

        // Step 6: Save incident
        Incident savedIncident = incidentRepository.save(incident);

        // Step 7: Record creation history
        recordHistory(
                savedIncident.getId(),
                "CREATED",
                "Incident created with priority "
                        + savedIncident.getPriority()
        );

        // Step 8: Return response
        return mapToResponse(savedIncident);
    }

    // Retrieve all incidents
    public List<IncidentResponse> getAllIncidents() {

        return incidentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Retrieve incident by ID
    public IncidentResponse getIncidentById(Long id) {

        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException(
                        "Incident not found with ID: " + id
                ));

        return mapToResponse(incident);
    }

    // Retrieve incidents by shipment ID
    public List<IncidentResponse> getIncidentsByShipmentId(
            Long shipmentId) {

        return incidentRepository.findByShipmentId(shipmentId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Assign incident to an employee
    @Transactional
    public IncidentResponse assignIncident(
            Long incidentId,
            IncidentAssignmentRequest request) {

        // Step 1: Find the incident
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new IncidentNotFoundException(
                        "Incident not found with ID: " + incidentId
                ));

        // Step 2: Prevent assignment of resolved incidents
        if ("RESOLVED".equalsIgnoreCase(incident.getStatus())) {

            throw new IllegalArgumentException(
                    "Cannot assign an already resolved incident"
            );
        }

        // Step 3: Assign employee
        incident.setAssignedTo(request.getAssignedTo());

        // Step 4: Update timestamp
        incident.setUpdatedAt(LocalDateTime.now());

        // Step 5: Save incident
        Incident updatedIncident = incidentRepository.save(incident);

        // Step 6: Record assignment history
        recordHistory(
                updatedIncident.getId(),
                "ASSIGNED",
                "Incident assigned to "
                        + updatedIncident.getAssignedTo()
        );

        // Step 7: Return response
        return mapToResponse(updatedIncident);
    }

    // Update incident status
    @Transactional
    public IncidentResponse updateIncidentStatus(
            Long incidentId,
            IncidentStatusRequest request) {

        // Step 1: Find incident
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new IncidentNotFoundException(
                        "Incident not found with ID: " + incidentId
                ));

        // Step 2: Get requested status
        String newStatus = request.getStatus().toUpperCase();

        // Step 3: Prevent updating resolved incidents
        if ("RESOLVED".equalsIgnoreCase(incident.getStatus())) {

            throw new IllegalArgumentException(
                    "Resolved incidents cannot be updated"
            );
        }

        // Step 4: Validate requested status
        if (!"IN_PROGRESS".equals(newStatus)) {

            throw new IllegalArgumentException(
                    "Only IN_PROGRESS status is allowed through this API"
            );
        }

        // Step 5: Check current status
        if (!"OPEN".equalsIgnoreCase(incident.getStatus())) {

            throw new IllegalArgumentException(
                    "Only OPEN incidents can be moved to IN_PROGRESS"
            );
        }

        // Step 6: Update status
        incident.setStatus(newStatus);
        incident.setUpdatedAt(LocalDateTime.now());

        // Step 7: Save incident
        Incident updatedIncident = incidentRepository.save(incident);

        // Step 8: Record status history
        recordHistory(
                updatedIncident.getId(),
                "STATUS_UPDATED",
                "Incident status changed from OPEN to IN_PROGRESS"
        );

        // Step 9: Return response
        return mapToResponse(updatedIncident);
    }

    // Resolve incident
    @Transactional
    public IncidentResponse resolveIncident(
            Long incidentId,
            IncidentResolutionRequest request) {

        // Step 1: Find incident
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new IncidentNotFoundException(
                        "Incident not found with ID: " + incidentId
                ));

        // Step 2: Prevent resolving an already resolved incident
        if ("RESOLVED".equalsIgnoreCase(incident.getStatus())) {

            throw new IllegalArgumentException(
                    "Incident is already resolved"
            );
        }

        // Step 3: Only IN_PROGRESS incidents can be resolved
        if (!"IN_PROGRESS".equalsIgnoreCase(incident.getStatus())) {

            throw new IllegalArgumentException(
                    "Only IN_PROGRESS incidents can be resolved"
            );
        }

        // Step 4: Update status
        incident.setStatus("RESOLVED");

        // Step 5: Store corrective action
        incident.setCorrectiveAction(
                request.getCorrectiveAction()
        );

        // Step 6: Update timestamps
        LocalDateTime now = LocalDateTime.now();

        incident.setResolvedAt(now);
        incident.setUpdatedAt(now);

        // Step 7: Save incident
        Incident resolvedIncident = incidentRepository.save(incident);

        // Step 8: Record resolution history
        recordHistory(
                resolvedIncident.getId(),
                "RESOLVED",
                "Incident resolved. Corrective action: "
                        + resolvedIncident.getCorrectiveAction()
        );

        // Step 9: Return response
        return mapToResponse(resolvedIncident);
    }

    // Retrieve complete history of an incident
    public List<IncidentHistoryResponse> getIncidentHistory(
            Long incidentId) {

        // Step 1: Verify incident exists
        incidentRepository.findById(incidentId)
                .orElseThrow(() -> new IncidentNotFoundException(
                        "Incident not found with ID: " + incidentId
                ));

        // Step 2: Retrieve history records
        List<IncidentHistory> history =
                incidentHistoryRepository
                        .findByIncidentIdOrderByPerformedAtAsc(incidentId);

        // Step 3: Convert entities into response DTOs
        return history.stream()
                .map(record -> new IncidentHistoryResponse(
                        record.getId(),
                        record.getIncidentId(),
                        record.getAction(),
                        record.getDetails(),
                        record.getPerformedAt()
                ))
                .toList();
    }
}
