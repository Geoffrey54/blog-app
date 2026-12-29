package com.api.blog_app.controller;

import com.api.blog_app.record.LoginRequest;
import com.api.blog_app.repository.AdminRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/blog/api")
public class LoginController {

    private final AuthenticationManager authenticationManager;

    public LoginController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest){
        UsernamePasswordAuthenticationToken usernamePassword = UsernamePasswordAuthenticationToken.unauthenticated(loginRequest.login(), loginRequest.password());
        Authentication auth = this.authenticationManager.authenticate(usernamePassword);
        return auth.getName();
    }
}
