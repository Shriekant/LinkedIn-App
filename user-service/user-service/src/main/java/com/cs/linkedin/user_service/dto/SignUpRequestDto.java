package com.cs.linkedin.user_service.dto;

import lombok.Data;

/**
 * Author: Shrikant Kundur
 * Created on: 14-04-2026 at 11:56
 * Description: [Write description here]
 */
@Data
public class SignUpRequestDto {

    private String name;
    private String email;
    private String password;
}
