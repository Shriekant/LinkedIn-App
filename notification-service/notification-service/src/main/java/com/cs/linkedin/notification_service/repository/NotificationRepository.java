package com.cs.linkedin.notification_service.repository;

import com.cs.linkedin.notification_service.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Author: Shrikant Kundur
 * Created on: 20-04-2026 at 11:43
 * Description: [Write description here]
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {


}
