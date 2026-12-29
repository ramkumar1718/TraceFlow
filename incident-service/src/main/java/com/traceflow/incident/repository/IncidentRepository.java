
package com.traceflow.incident.repository;

import com.traceflow.incident.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Long> {

    List<Incident> findByShipmentId(Long shipmentId);

    List<Incident> findByStatus(String status);

    List<Incident> findByPriority(String priority);

    boolean existsByRiskId(Long riskId);

}
