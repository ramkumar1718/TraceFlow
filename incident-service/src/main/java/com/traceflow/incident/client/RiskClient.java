
package com.traceflow.incident.client;

import com.traceflow.incident.dto.ApiResponse;
import com.traceflow.incident.dto.RiskResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "risk-service", url = "http://localhost:8082")
public interface RiskClient {

    @GetMapping("/api/risks/shipments/{shipmentId}")
    ApiResponse<List<RiskResponse>> getRisksByShipmentId(
            @PathVariable("shipmentId") Long shipmentId
    );
}
