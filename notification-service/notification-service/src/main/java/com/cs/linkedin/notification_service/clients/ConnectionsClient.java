package com.cs.linkedin.notification_service.clients;

import com.cs.linkedin.notification_service.dto.PersonDto;
import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * Author: Shrikant Kundur
 * Created on: 19-04-2026 at 14:01
 * Description: [Write description here]
 */
@FeignClient(name = "connections-service", path="/connections")
public interface ConnectionsClient {

    @GetMapping("/core/first-degree")
    List<PersonDto> getFistConnections(@RequestHeader("X-User-Id") Long userId);
}
