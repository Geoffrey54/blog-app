package com.api.blog_app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/blog/api/admin")
public class AdminRestController {

    @GetMapping("/me")
    public String adminMe(Authentication auth){
        return auth.getName();
    }
}
