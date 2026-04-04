package com.kshrd.demospringjwtpp.service;

import com.kshrd.demospringjwtpp.model.request.AppUserRequest;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AppUserService extends UserDetailsService {
    void registerUser(AppUserRequest appUserRequest);
}
