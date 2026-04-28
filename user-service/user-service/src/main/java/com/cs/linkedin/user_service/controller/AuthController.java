package com.cs.linkedin.user_service.controller;

import com.cs.linkedin.user_service.dto.LoginRequestDto;
import com.cs.linkedin.user_service.dto.SignUpRequestDto;
import com.cs.linkedin.user_service.dto.UserDto;
import com.cs.linkedin.user_service.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author: Shrikant Kundur
 * Created on: 14-04-2026 at 11:51
 * Description: [Write description here]
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signUp(@RequestBody SignUpRequestDto signupRequestDto) throws BadRequestException {
        UserDto userDto = authService.signUp(signupRequestDto);
        return new ResponseEntity<>(userDto, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDto loginRequestDto) throws BadRequestException {
        String token = authService.login(loginRequestDto);
        return ResponseEntity.ok(token);
    }
}
