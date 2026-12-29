
package com.traceflow.risk.repository;

import com.traceflow.risk.entity.ShipmentRisk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShipmentRiskRepository
        extends JpaRepository<ShipmentRisk, Long> {

    List<ShipmentRisk> findByShipmentId(Long shipmentId);
    boolean existsByTrackingEventId(Long trackingEventId);
    boolean existsByShipmentIdAndRiskType(
            Long shipmentId,
            String riskType
    );
}
