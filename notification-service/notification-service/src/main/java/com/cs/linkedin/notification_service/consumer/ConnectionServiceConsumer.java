package com.cs.linkedin.notification_service.consumer;

import com.cs.linkedin.connections_service.event.AcceptConnectionRequestEvent;
import com.cs.linkedin.connections_service.event.SendConnectionRequestEvent;
import com.cs.linkedin.notification_service.service.SendNotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * Author: Shrikant Kundur
 * Created on: 20-04-2026 at 17:58
 * Description: [Write description here]
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ConnectionServiceConsumer {


    private final SendNotificationService sendNotification;

    @KafkaListener(topics = "send-connection-request-topic")
    public void handleSendConnectionRequest(SendConnectionRequestEvent sendConnectionRequestEvent)
    {
            log.info("handle connections: handleSendConnectionsRequest:{}", sendConnectionRequestEvent);
            String message = "You have received a connection request from user with id: %d"+sendConnectionRequestEvent.getSenderId();

            sendNotification.send(sendConnectionRequestEvent.getReceiverId(),message);
    }



    @KafkaListener(topics = "accept-connection-request-topic")
    public void handleSendConnectionRequest(AcceptConnectionRequestEvent acceptConnectionRequestEvent)
    {
        log.info("handle connections: handleAcceptConnectionsRequest:{}", acceptConnectionRequestEvent);
        String message = "Your connection request accepted by the user with id %d"+acceptConnectionRequestEvent.getReceiverId();
        sendNotification.send(acceptConnectionRequestEvent.getSenderId(), message);
    }

}
