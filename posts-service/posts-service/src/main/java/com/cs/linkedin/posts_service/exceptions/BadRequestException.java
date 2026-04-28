package com.cs.linkedin.posts_service.exceptions;

/**
 * Author: Shrikant Kundur
 * Created on: 12-04-2026 at 19:59
 * Description: [Write description here]
 */
public class BadRequestException extends RuntimeException{

    public BadRequestException(String message) {
        super(message);
    }
}
