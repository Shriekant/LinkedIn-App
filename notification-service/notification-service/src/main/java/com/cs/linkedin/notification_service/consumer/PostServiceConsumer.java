package com.cs.linkedin.notification_service.consumer;

import com.cs.linkedin.notification_service.clients.ConnectionsClient;
import com.cs.linkedin.notification_service.dto.PersonDto;
import com.cs.linkedin.notification_service.entity.Notification;
import com.cs.linkedin.notification_service.repository.NotificationRepository;
import com.cs.linkedin.notification_service.service.SendNotificationService;
import com.cs.linkedin.posts_service.event.PostCreatedEvent;
import com.cs.linkedin.posts_service.event.PostLikedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Author: Shrikant Kundur
 * Created on: 20-04-2026 at 11:39
 * Description: [Write description here]
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class PostServiceConsumer {

    private final ConnectionsClient connectionsClient;

    private final NotificationRepository notificationRepository;

    private final SendNotificationService sendNotification;

    @KafkaListener(topics = "post-created-topic")
    public void handlePostCreated(PostCreatedEvent postCreatedEvent)
    {
        log.info("Sending notifications: handlePostCreated");
        try
        {
            List<PersonDto> firstConnections = connectionsClient.getFistConnections(postCreatedEvent.getCreatorId());

            for(PersonDto connection:firstConnections)
            {
                sendNotification.send(connection.getUserId(),"Your connection" +postCreatedEvent.getCreatorId()+"created a post");
            }
        }
        catch (Exception e)
        {
            if(e instanceof RuntimeException)
            {
                System.out.println("first Degree connections{}" +e.getLocalizedMessage());
            }
        }

    }

    @KafkaListener(topics = "post-liked-topic")
    public void handlePostLikedEvent(PostLikedEvent postLikedEvent)
    {
        log.info("Sending notification: handlePostLikedEvent");
        String message = String.format("Hi, Your post, %d has been liked by %d", postLikedEvent.getPostId(), postLikedEvent.getLikedByUserId());

        sendNotification.send(postLikedEvent.getCreatorId(), message);
    }



}
