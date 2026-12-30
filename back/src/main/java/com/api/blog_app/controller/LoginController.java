package com.api.blog_app.controller;

import com.api.blog_app.record.LoginRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@RestController
@RequestMapping("/blog/api")
public class LoginController {

    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;

    public LoginController(AuthenticationManager authenticationManager, JwtEncoder jwtEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtEncoder = jwtEncoder;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest){
        UsernamePasswordAuthenticationToken usernamePassword = UsernamePasswordAuthenticationToken.unauthenticated(loginRequest.login(), loginRequest.password());
        Authentication auth = this.authenticationManager.authenticate(usernamePassword);
        JwtClaimsSet jwt = JwtClaimsSet.builder().subject(auth.getName()).issuedAt(Instant.now()).expiresAt(Instant.now().plus(1, ChronoUnit.HOURS)).build();
        JwtEncoderParameters parameters = JwtEncoderParameters.from(jwt);
        Jwt finalJwt = jwtEncoder.encode(parameters);
        return finalJwt.getTokenValue();
    }
}
