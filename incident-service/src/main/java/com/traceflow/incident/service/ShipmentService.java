package com.traceflow.incident.service;

import com.traceflow.incident.client.ShipmentClient;
import com.traceflow.incident.dto.ShipmentResponse;
import org.springframework.stereotype.Service;

@Service
public class ShipmentService {

    private final ShipmentClient shipmentClient;

    public ShipmentService(ShipmentClient shipmentClient) {
        this.shipmentClient = shipmentClient;
    }

    public ShipmentResponse getShipmentById(Long id) {
        return shipmentClient.getShipmentById(id);
    }
}