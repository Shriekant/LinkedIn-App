package com.cs.linkedin.connections_service.contoller;

import com.cs.linkedin.connections_service.entity.Person;
import com.cs.linkedin.connections_service.service.ConnectionsService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Author: Shrikant Kundur
 * Created on: 17-04-2026 at 23:50
 * Description: [Write description here]
 */
@RestController
@RequestMapping("/core")
@RequiredArgsConstructor
public class ConnectionsController {

    private final ConnectionsService connectionsService;

    @GetMapping("/first-degree")
    public ResponseEntity<List<Person>> getFistConnections()
    {
        return ResponseEntity.ok(connectionsService.getFirstDegreeConnections());
    }

    @PostMapping("/request/{userId}")
    public ResponseEntity<Boolean> sendConnectionsRequest(@PathVariable Long userId)
    {
        return ResponseEntity.ok(connectionsService.sentConnectionRequest(userId));
    }

    @PostMapping("/accept/{userId}")
    public ResponseEntity<Boolean> acceptConnectionsRequest(@PathVariable Long userId)
    {
        return ResponseEntity.ok(connectionsService.acceptConnectionRequest(userId));
    }

    @PostMapping("/reject/{userId}")
    public ResponseEntity<Boolean> rejectConnectionsRequest(@PathVariable Long userId)
    {
        return ResponseEntity.ok(connectionsService.rejectConnectionRequest(userId));
    }
}
