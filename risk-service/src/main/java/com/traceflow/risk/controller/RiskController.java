package com.traceflow.risk.controller;

import com.traceflow.risk.dto.ApiResponse;
import com.traceflow.risk.dto.ShipmentRiskResponse;
import com.traceflow.risk.service.RiskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/risks")
public class RiskController {

    private final RiskService riskService;

    public RiskController(RiskService riskService) {
        this.riskService = riskService;
    }

    @PostMapping("/shipments/{shipmentId}/evaluate-temperature")
    public ApiResponse<List<ShipmentRiskResponse>> evaluateTemperatureRisks(
            @PathVariable Long shipmentId) {

        List<ShipmentRiskResponse> risks =
                riskService.evaluateTemperatureRisks(shipmentId);

        return new ApiResponse<>(
                "Temperature risk evaluation completed successfully",
                risks
        );
    }

    @PostMapping("/shipments/{shipmentId}/evaluate-delay")
    public ApiResponse<List<ShipmentRiskResponse>> evaluateDeliveryDelayRisk(
            @PathVariable Long shipmentId) {

        List<ShipmentRiskResponse> risks =
                riskService.evaluateDeliveryDelayRisk(shipmentId);

        return new ApiResponse<>(
                "Delivery delay risk evaluation completed successfully",
                risks
        );
    }

    @GetMapping
    public ApiResponse<List<ShipmentRiskResponse>> getAllRisks() {

        List<ShipmentRiskResponse> risks =
                riskService.getAllRisks();

        return new ApiResponse<>(
                "All shipment risks retrieved successfully",
                risks
        );
    }

    @GetMapping("/shipments/{shipmentId}")
    public ApiResponse<List<ShipmentRiskResponse>> getRisksByShipmentId(
            @PathVariable Long shipmentId) {

        List<ShipmentRiskResponse> risks =
                riskService.getRisksByShipmentId(shipmentId);

        return new ApiResponse<>(
                "Shipment risks retrieved successfully",
                risks
        );
    }

}