package com.traceflow.risk.service;

import com.traceflow.risk.client.ShipmentClient;
import com.traceflow.risk.dto.ApiResponse;
import com.traceflow.risk.dto.ShipmentResponse;
import com.traceflow.risk.dto.TrackingEventResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShipmentDataService {

    private final ShipmentClient shipmentClient;

    public ShipmentDataService(ShipmentClient shipmentClient) {
        this.shipmentClient = shipmentClient;
    }

    public ShipmentResponse getShipmentById(Long shipmentId) {

        ApiResponse<ShipmentResponse> response =
                shipmentClient.getShipmentById(shipmentId);

        return response.getData();
    }

    public List<TrackingEventResponse> getTrackingHistory(
            Long shipmentId) {

        ApiResponse<List<TrackingEventResponse>> response =
                shipmentClient.getTrackingHistory(shipmentId);

        return response.getData();
    }
}