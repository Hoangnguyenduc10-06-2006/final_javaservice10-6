package com.example.job_portal_systemapi.controller;


import com.example.job_portal_systemapi.model.dto.request.RegisterRequest;
import com.example.job_portal_systemapi.model.dto.response.ApiDataResponse;
import com.example.job_portal_systemapi.model.dto.response.UserResponse;
import com.example.job_portal_systemapi.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiDataResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest registerRequest){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Đăng ký thành công",
                authService.registerUser(registerRequest),
                null,
                HttpStatus.CREATED
        ),HttpStatus.CREATED);
    }
}
