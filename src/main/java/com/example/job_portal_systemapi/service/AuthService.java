package com.example.job_portal_systemapi.service;

import com.example.job_portal_systemapi.model.dto.request.RegisterRequest;
import com.example.job_portal_systemapi.model.dto.response.UserResponse;


public interface AuthService {
    UserResponse registerUser(RegisterRequest registerRequest);
}
