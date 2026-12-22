package com.traceflow.notification.repository;

import com.traceflow.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByIncidentId(Long incidentId);

    List<Notification> findByShipmentId(Long shipmentId);

    List<Notification> findByStatus(String status);

}
