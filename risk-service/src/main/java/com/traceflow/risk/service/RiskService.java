package com.traceflow.risk.service;

import com.traceflow.risk.dto.ShipmentResponse;
import com.traceflow.risk.dto.ShipmentRiskResponse;
import com.traceflow.risk.dto.TrackingEventResponse;
import com.traceflow.risk.entity.ShipmentRisk;
import com.traceflow.risk.repository.ShipmentRiskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class RiskService {

    private final ShipmentDataService shipmentDataService;
    private final ShipmentRiskRepository shipmentRiskRepository;

    public RiskService(
            ShipmentDataService shipmentDataService,
            ShipmentRiskRepository shipmentRiskRepository) {

        this.shipmentDataService = shipmentDataService;
        this.shipmentRiskRepository = shipmentRiskRepository;
    }

    private ShipmentRiskResponse mapToResponse(ShipmentRisk risk) {

        return new ShipmentRiskResponse(
                risk.getId(),
                risk.getShipmentId(),
                risk.getTrackingEventId(),
                risk.getRiskType(),
                risk.getSeverity(),
                risk.getDescription(),
                risk.getDetectedAt()
        );
    }

    public List<ShipmentRiskResponse> evaluateTemperatureRisks(Long shipmentId) {

        ShipmentResponse shipment =
                shipmentDataService.getShipmentById(shipmentId);

        if (shipment.getMinTemperature() == null ||
                shipment.getMaxTemperature() == null) {

            throw new IllegalStateException(
                    "Temperature limits are not configured for shipment ID: "
                            + shipmentId
            );
        }

        Double minTemperature = shipment.getMinTemperature();
        Double maxTemperature = shipment.getMaxTemperature();

        List<TrackingEventResponse> trackingEvents =
                shipmentDataService.getTrackingHistory(shipmentId);

        List<ShipmentRiskResponse> detectedRisks = new ArrayList<>();

        for (TrackingEventResponse event : trackingEvents) {

            Double recordedTemperature = event.getTemperature();

            if (recordedTemperature == null) {
                continue;
            }

            boolean temperatureViolation =
                    recordedTemperature < minTemperature ||
                            recordedTemperature > maxTemperature;

            if (!temperatureViolation) {
                continue;
            }

            boolean riskAlreadyExists =
                    shipmentRiskRepository.existsByTrackingEventId(
                            event.getId()
                    );

            if (riskAlreadyExists) {
                continue;
            }

            double deviation;

            if (recordedTemperature < minTemperature) {
                deviation = minTemperature - recordedTemperature;
            } else {
                deviation = recordedTemperature - maxTemperature;
            }

            String severity = deviation > 2.0 ? "HIGH" : "MEDIUM";

            String description =
                    "Temperature violation detected at " +
                            event.getLocation() +
                            ". Recorded temperature: " +
                            recordedTemperature +
                            "°C. Permitted range: " +
                            minTemperature +
                            "°C to " +
                            maxTemperature +
                            "°C.";

            ShipmentRisk risk = new ShipmentRisk();

            risk.setShipmentId(shipmentId);
            risk.setTrackingEventId(event.getId());
            risk.setRiskType("TEMPERATURE");
            risk.setSeverity(severity);
            risk.setDescription(description);
            risk.setDetectedAt(LocalDateTime.now());

            ShipmentRisk savedRisk =
                    shipmentRiskRepository.save(risk);

            detectedRisks.add(mapToResponse(savedRisk));
        }

        return detectedRisks;
    }

    public List<ShipmentRiskResponse> evaluateDeliveryDelayRisk(Long shipmentId) {

        ShipmentResponse shipment =
                shipmentDataService.getShipmentById(shipmentId);

        List<ShipmentRiskResponse> detectedRisks = new ArrayList<>();

        // Step 1: Skip shipments that are already delivered
        if ("DELIVERED".equalsIgnoreCase(shipment.getStatus())) {
            return detectedRisks;
        }

        // Step 2: Check whether a delivery-delay risk already exists
        boolean riskAlreadyExists =
                shipmentRiskRepository.existsByShipmentIdAndRiskType(
                        shipmentId,
                        "DELIVERY_DELAY"
                );

        if (riskAlreadyExists) {
            return detectedRisks;
        }

        // Step 3: Get expected delivery date and current date
        LocalDate expectedDeliveryDate =
                shipment.getExpectedDeliveryDate();

        LocalDate today = LocalDate.now();


        // Step 4: Check whether the expected delivery date has arrived
        if (today.isBefore(expectedDeliveryDate)) {
            return detectedRisks;
        }

        // Step 5: Calculate overdue days
        long overdueDays =
                ChronoUnit.DAYS.between(expectedDeliveryDate, today);

        // Step 6: Determine risk severity
        String severity =
                overdueDays > 2 ? "HIGH" : "MEDIUM";

        // Step 7: Prepare risk description
        String description =
                "Delivery delay detected. Expected delivery date: " +
                        expectedDeliveryDate +
                        ". Current date: " +
                        today +
                        ". Overdue days: " +
                        overdueDays + ".";

        // Step 8: Create ShipmentRisk entity
        ShipmentRisk risk = new ShipmentRisk();

        risk.setShipmentId(shipmentId);
        risk.setTrackingEventId(null);
        risk.setRiskType("DELIVERY_DELAY");
        risk.setSeverity(severity);
        risk.setDescription(description);
        risk.setDetectedAt(LocalDateTime.now());

        // Step 9: Save risk in database
        ShipmentRisk savedRisk =
                shipmentRiskRepository.save(risk);

        // Step 10: Convert entity into response DTO
        detectedRisks.add(mapToResponse(savedRisk));

        return detectedRisks;
    }

    public List<ShipmentRiskResponse> getAllRisks() {

        return shipmentRiskRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ShipmentRiskResponse> getRisksByShipmentId(Long shipmentId) {

        return shipmentRiskRepository.findByShipmentId(shipmentId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

}