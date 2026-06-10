package com.example.job_portal_systemapi.service.impl;

import com.example.job_portal_systemapi.enums.RoleEnum;
import com.example.job_portal_systemapi.exception.ConfirmPassNotTrue;
import com.example.job_portal_systemapi.exception.EmailExist;
import com.example.job_portal_systemapi.exception.UsernameExist;
import com.example.job_portal_systemapi.model.dto.request.RegisterRequest;
import com.example.job_portal_systemapi.model.dto.response.UserResponse;
import com.example.job_portal_systemapi.model.entity.Users;
import com.example.job_portal_systemapi.repository.UserRepository;
import com.example.job_portal_systemapi.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserResponse registerUser(RegisterRequest registerRequest) {

        if (!registerRequest.getPassword().equals(registerRequest.getConfirmPassword())) {
            throw new ConfirmPassNotTrue("Mật khẩu xác nhận không khớp");
        }

        if(userRepository.existsByUsername(registerRequest.getUsername())){
            throw new UsernameExist("Username đã tồn tại");

        }

        if (userRepository.existsByEmail(registerRequest.getEmail())){
            throw new EmailExist("Email đã tồn tại");
        }

        Users user = Users.builder()
                .username(registerRequest.getUsername())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(RoleEnum.ROLE_CANDIDATE)
                .active(true)
                .build();

        Users newUser =userRepository.save(user);

        return UserResponse.builder()
                .id(newUser.getId())
                .username(newUser.getUsername())
                .email(newUser.getEmail())
                .role(newUser.getRole())
                .active(newUser.getActive())
                .build();
    }
}
