package com.cs.linkedin.posts_service.exceptions;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

/**
 * Author: Shrikant Kundur
 * Created on: 12-04-2026 at 19:55
 * Description: [Write description here]
 */
@Data
public class ApiError {

    private LocalDateTime timestamp;
    private HttpStatus statusCode;
    private String error;

    public ApiError() {
        this.timestamp = timestamp;
    }

    public ApiError(String error,HttpStatus statusCode) {
        this.statusCode = statusCode;
        this.error = error;
    }
}
