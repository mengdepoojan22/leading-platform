package com.lending.lending_platform.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

@Slf4j
@RestController
@RequiredArgsConstructor
public class UserController {

    @GetMapping("/profile")
    public String profile(Authentication authentication){
        log.info("Authenticated user: {}", authentication.getName());
        return "User Profile Accessed";
    }

}
