package com.cs.linkedin.posts_service.event;

import lombok.Builder;
import lombok.Data;

/**
 * Author: Shrikant Kundur
 * Created on: 19-04-2026 at 19:53
 * Description: [Write description here]
 */
@Data
@Builder
public class PostCreatedEvent {

    Long creatorId;
    String content;
    Long postId;
}
