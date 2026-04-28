package com.cs.linkedin.posts_service.dto;

import jakarta.persistence.Column;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * Author: Shrikant Kundur
 * Created on: 12-04-2026 at 16:05
 * Description: [Write description here]
 */

@Data
public class PostDto {

    private Long id;
    private String content;
    private Long userId ;
    private LocalDateTime createdAt;
}
