package com.cs.linkedin.connections_service.service;

import com.cs.linkedin.connections_service.auth.UserContextHolder;
import com.cs.linkedin.connections_service.entity.Person;
import com.cs.linkedin.connections_service.event.AcceptConnectionRequestEvent;
import com.cs.linkedin.connections_service.event.SendConnectionRequestEvent;
import com.cs.linkedin.connections_service.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Author: Shrikant Kundur
 * Created on: 17-04-2026 at 23:51
 * Description: [Write description here]
 */

@Service
@RequiredArgsConstructor
@Slf4j
public class ConnectionsService {

    private final PersonRepository personRepository;

    private final KafkaTemplate<Long, SendConnectionRequestEvent> sendConnectionRequestEventKafkaTemplate;

    private final KafkaTemplate<Long, AcceptConnectionRequestEvent> acceptConnectionRequestEventKafkaTemplate;



    public List<Person> getFirstDegreeConnections()
    {
        Long userId = UserContextHolder.getCurrentUserId();
        log.info("Getting first degree connection for user with id:{}", userId);
        return personRepository.getFirstDegreeConnections(userId);
    }

    public Boolean sentConnectionRequest(Long receiverId) {

        Long senderId = UserContextHolder.getCurrentUserId();

        log.info("Trying to send connection Request, sender:{}, receiver:{}", senderId, receiverId);

        if(senderId.equals(receiverId))
        {
            throw new RuntimeException("Sender and Receiver can not be same");
        }

        boolean alreadySentRequest = personRepository.connectionRequestExists(senderId, receiverId);

        if(alreadySentRequest)
        {
            throw new RuntimeException("Connection Request already sent, can not send again");
        };

        boolean alreadyConnected = personRepository.alreadyConnected(senderId, receiverId);

        if(alreadyConnected)
        {
            throw new RuntimeException("User already connected, can not add connection");
        };

        log.info("Successfully sent the connection request");
        personRepository.addConnectionRequest(senderId,receiverId);

        SendConnectionRequestEvent event = SendConnectionRequestEvent.builder()
                .senderId(senderId)
                .receiverId(receiverId)
                .build();

        sendConnectionRequestEventKafkaTemplate.send("send-connection-request-topic",event);

        return true;
    }

    public Boolean acceptConnectionRequest(Long senderId) {

        Long receiverId = UserContextHolder.getCurrentUserId();

        boolean connectionRequestExists = personRepository.connectionRequestExists(senderId, receiverId);

        if(!connectionRequestExists)
        {
            throw  new RuntimeException("No Connection Request Exist to accept");
        }

        personRepository.acceptConnectionRequest(senderId,receiverId);

        log.info("Successfully accepted the connection request, sender{}, receiver{}",senderId,receiverId);

        AcceptConnectionRequestEvent event = AcceptConnectionRequestEvent.builder()
                .senderId(senderId)
                .receiverId(receiverId)
                .build();

        acceptConnectionRequestEventKafkaTemplate.send("accept-connection-request-topic",event);

        return true;
    }

    public Boolean rejectConnectionRequest(Long senderId) {

        Long receiverId = UserContextHolder.getCurrentUserId();

        boolean connectionRequestExists = personRepository.connectionRequestExists(senderId, receiverId);

        if(!connectionRequestExists)
        {
            throw  new RuntimeException("No Connection Request Exist to reject");
        }

        personRepository.rejectConnectionRequest(senderId,receiverId);

        return true;

    }
}
