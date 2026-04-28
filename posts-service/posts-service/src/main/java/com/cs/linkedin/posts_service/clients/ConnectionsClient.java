package com.cs.linkedin.posts_service.clients;

import com.cs.linkedin.posts_service.dto.PersonDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * Author: Shrikant Kundur
 * Created on: 19-04-2026 at 14:01
 * Description: [Write description here]
 */
@FeignClient(name = "connections-service", path="/connections", url="${CONNECTIONS_SERVICE_URI:}")
public interface ConnectionsClient {

    @GetMapping("/core/first-degree")
    List<PersonDto> getFistConnections();
}
