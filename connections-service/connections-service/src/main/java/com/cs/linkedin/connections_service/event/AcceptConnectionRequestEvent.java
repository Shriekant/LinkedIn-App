package com.cs.linkedin.connections_service.event;

import lombok.Builder;
import lombok.Data;

/**
 * Author: Shrikant Kundur
 * Created on: 20-04-2026 at 16:35
 * Description: [Write description here]
 */
@Data
@Builder
public class AcceptConnectionRequestEvent {

    private Long senderId;
    private Long receiverId;
}
