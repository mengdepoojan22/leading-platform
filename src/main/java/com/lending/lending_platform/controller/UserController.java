package com.lending.lending_platform.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

@RestController
@RequiredArgsConstructor
public class UserController {

    @GetMapping("/profile")
    public String profile(Authentication authentication){

        System.out.println("AUTH : "+authentication);

        return "User Profile Accessed";
    }

}
