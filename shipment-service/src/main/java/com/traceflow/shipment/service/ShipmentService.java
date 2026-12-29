
package com.traceflow.shipment.service;

import com.traceflow.shipment.dto.ShipmentRequest;
import com.traceflow.shipment.dto.ShipmentResponse;
import com.traceflow.shipment.dto.ShipmentStatusRequest;
import com.traceflow.shipment.entity.Shipment;
import com.traceflow.shipment.exception.DuplicateTrackingNumberException;
import com.traceflow.shipment.exception.ShipmentNotFoundException;
import com.traceflow.shipment.repository.ShipmentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    public ShipmentService(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    // Convert Shipment Entity into Response DTO
    private ShipmentResponse mapToResponse(Shipment shipment) {
        return new ShipmentResponse(
                shipment.getId(),
                shipment.getTrackingNumber(),
                shipment.getOrigin(),
                shipment.getDestination(),
                shipment.getStatus(),
                shipment.getExpectedDeliveryDate(),
                shipment.getMinTemperature(),
                shipment.getMaxTemperature()
        );
    }

    // Get all shipments
    public List<ShipmentResponse> getAllShipments() {

        return shipmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get shipment by ID
    public ShipmentResponse getShipmentById(Long id) {

        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() ->
                        new ShipmentNotFoundException(
                                "Shipment not found with ID: " + id));

        return mapToResponse(shipment);
    }

    // Create shipment
    public ShipmentResponse createShipment(ShipmentRequest request) {

        if (shipmentRepository.existsByTrackingNumber(
                request.getTrackingNumber())) {

            throw new DuplicateTrackingNumberException(
                    "Tracking number already exists: "
                            + request.getTrackingNumber());
        }

        Shipment shipment = new Shipment();

        shipment.setTrackingNumber(request.getTrackingNumber());
        shipment.setOrigin(request.getOrigin());
        shipment.setDestination(request.getDestination());
        shipment.setStatus(request.getStatus());
        shipment.setMinTemperature(request.getMinTemperature());
        shipment.setMaxTemperature(request.getMaxTemperature());
        shipment.setExpectedDeliveryDate(
                request.getExpectedDeliveryDate());

        Shipment savedShipment = shipmentRepository.save(shipment);

        return mapToResponse(savedShipment);
    }

    // Update shipment
    public ShipmentResponse updateShipment(
            Long id, ShipmentRequest request) {

        Shipment existingShipment = shipmentRepository.findById(id)
                .orElseThrow(() ->
                        new ShipmentNotFoundException(
                                "Shipment not found with ID: " + id));

        if (shipmentRepository.existsByTrackingNumber(
                request.getTrackingNumber())
                && !existingShipment.getTrackingNumber()
                .equals(request.getTrackingNumber())) {

            throw new DuplicateTrackingNumberException(
                    "Tracking number already exists: "
                            + request.getTrackingNumber());
        }

        existingShipment.setTrackingNumber(request.getTrackingNumber());
        existingShipment.setOrigin(request.getOrigin());
        existingShipment.setDestination(request.getDestination());
        existingShipment.setStatus(request.getStatus());
        existingShipment.setMinTemperature(request.getMinTemperature());
        existingShipment.setMaxTemperature(request.getMaxTemperature());
        existingShipment.setExpectedDeliveryDate(
                request.getExpectedDeliveryDate());

        Shipment updatedShipment =
                shipmentRepository.save(existingShipment);

        return mapToResponse(updatedShipment);
    }

    // Update shipment status
    public ShipmentResponse updateShipmentStatus(
            Long id, ShipmentStatusRequest request) {

        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() ->
                        new ShipmentNotFoundException(
                                "Shipment not found with ID: " + id));

        shipment.setStatus(request.getStatus());

        Shipment updatedShipment =
                shipmentRepository.save(shipment);

        return mapToResponse(updatedShipment);
    }
}
