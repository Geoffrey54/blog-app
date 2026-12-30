package com.api.blog_app.configuration;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;


@Configuration
public class SecurityConfig {

    @Value("${JWT_SECRET}")
    private String jwtSecret;

    @Bean
    public SecurityFilterChain web(HttpSecurity http) throws Exception {
        http.headers((header) -> header.frameOptions(
                        HeadersConfigurer.FrameOptionsConfig::sameOrigin
                ))
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests((authorize) -> authorize
                        .requestMatchers("/blog/api/admin/**").authenticated().anyRequest().permitAll()

                ).oauth2ResourceServer((jwt) -> jwt.jwt(Customizer.withDefaults()));

        return http.build();
    }

    @Bean
    public SecretKey secretkey(){
        return new SecretKeySpec(jwtSecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
    }

    @Bean
    public PasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager auth(AuthenticationConfiguration authConf){
       return authConf.getAuthenticationManager();
    }

    @Bean
    public JwtEncoder jwtEncoder(SecretKey secretkey) {
        return NimbusJwtEncoder.withSecretKey(secretkey).build();
    }

    @Bean
    public JwtDecoder jwtDecoder(SecretKey secretkey) {
        return NimbusJwtDecoder.withSecretKey(secretkey).build();
    }

}
