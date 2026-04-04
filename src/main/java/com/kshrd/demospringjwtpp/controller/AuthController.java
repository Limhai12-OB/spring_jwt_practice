package com.kshrd.demospringjwtpp.controller;

import com.kshrd.demospringjwtpp.jwt.JwtUtils;
import com.kshrd.demospringjwtpp.model.request.AppUserRequest;
import com.kshrd.demospringjwtpp.model.request.LoginRequest;
import com.kshrd.demospringjwtpp.model.response.ApiResponse;
import com.kshrd.demospringjwtpp.service.AppUserService;
import com.kshrd.demospringjwtpp.utils.SecurityUtils;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AppUserService appUserService;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authManager;

    @PostMapping
    public ApiResponse<String> login(@RequestBody LoginRequest request) {

       try {
           authManager.authenticate(new UsernamePasswordAuthenticationToken(
                   request.getEmail(),
                   request.getPassword())
           );

           String token = jwtUtils.generateToken(request.getEmail());

           return ApiResponse.<String>builder()
                   .message("login successfully")
                   .status(HttpStatus.OK)
                   .timestamp(Instant.now())
                   .payload(token)
                   .build();

       } catch (Exception e) {
           System.out.println(e);
       }

        return null;
    }

    @SecurityRequirement(name = "bearerAuth")
    @PutMapping("/me")
    public String updateMe() {
        System.out.println(SecurityUtils.getCurrentEmail());
        return SecurityUtils.getCurrentEmail();
    }

    @SecurityRequirement(name = "bearerAuth")
    @PostMapping("/register")
    public ApiResponse<String> registerUser(@RequestBody AppUserRequest appUserRequest){
        try{
            appUserService.registerUser(appUserRequest);
            return ApiResponse.<String>builder()
                    .status(HttpStatus.OK)
                    .message("Registered Succ")
                    .timestamp(Instant.now())
                    .payload("Created")
                    .build();
        }catch (Exception e){
            System.out.println(e);
        }
        return null;
    }
}
