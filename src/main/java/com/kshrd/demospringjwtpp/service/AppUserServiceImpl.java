package com.kshrd.demospringjwtpp.service;

import com.kshrd.demospringjwtpp.model.entity.AppUser;
import com.kshrd.demospringjwtpp.model.request.AppUserRequest;
import com.kshrd.demospringjwtpp.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserServiceImpl implements AppUserService{

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        AppUser appUser = appUserRepository.findUserByEmail(email);

        if(appUser == null) {
            System.out.println("User not found");
        }

        return appUser;
    }

    @Override
    public void registerUser(AppUserRequest appUserRequest) {
        String pw = passwordEncoder.encode(appUserRequest.getPassword());
        AppUserRequest appUserRequest1 = new AppUserRequest();
        appUserRequest1.setFullName(appUserRequest.getFullName());
        appUserRequest1.setEmail(appUserRequest.getEmail());
        appUserRequest1.setPassword(pw);
        appUserRepository.registerUser(appUserRequest1);
    }
}
