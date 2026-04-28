package com.cs.linkedin.posts_service.exceptions;

/**
 * Author: Shrikant Kundur
 * Created on: 12-04-2026 at 19:58
 * Description: [Write description here]
 */
public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
