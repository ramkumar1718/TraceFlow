package com.traceflow.shipment.service;

import com.traceflow.shipment.dto.TrackingEventRequest;
import com.traceflow.shipment.dto.TrackingEventResponse;
import com.traceflow.shipment.entity.Shipment;
import com.traceflow.shipment.entity.TrackingEvent;
import com.traceflow.shipment.exception.ShipmentNotFoundException;
import com.traceflow.shipment.repository.ShipmentRepository;
import com.traceflow.shipment.repository.TrackingEventRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TrackingEventService {

    private final TrackingEventRepository trackingEventRepository;
    private final ShipmentRepository shipmentRepository;

    public TrackingEventService(
            TrackingEventRepository trackingEventRepository,
            ShipmentRepository shipmentRepository) {

        this.trackingEventRepository = trackingEventRepository;
        this.shipmentRepository = shipmentRepository;
    }

    private TrackingEventResponse mapToResponse(
            TrackingEvent trackingEvent) {

        return new TrackingEventResponse(
                trackingEvent.getId(),
                trackingEvent.getShipmentId(),
                trackingEvent.getLocation(),
                trackingEvent.getTemperature(),
                trackingEvent.getDescription(),
                trackingEvent.getEventTime()
        );
    }

    public TrackingEventResponse createTrackingEvent(
            Long shipmentId,
            TrackingEventRequest request) {

        Shipment shipment = shipmentRepository.findById(shipmentId)
                .orElseThrow(() -> new ShipmentNotFoundException(
                        "Shipment not found with ID: " + shipmentId
                ));

        TrackingEvent trackingEvent = new TrackingEvent();

        trackingEvent.setShipmentId(shipment.getId());
        trackingEvent.setLocation(request.getLocation());
        trackingEvent.setTemperature(request.getTemperature());
        trackingEvent.setDescription(request.getDescription());
        trackingEvent.setEventTime(LocalDateTime.now());

        TrackingEvent savedEvent =
                trackingEventRepository.save(trackingEvent);

        return mapToResponse(savedEvent);
    }

    public List<TrackingEventResponse> getTrackingHistory(
            Long shipmentId) {

        shipmentRepository.findById(shipmentId)
                .orElseThrow(() -> new ShipmentNotFoundException(
                        "Shipment not found with ID: " + shipmentId
                ));

        return trackingEventRepository.findByShipmentIdOrderByEventTimeAsc(shipmentId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
}