package com.api.blog_app.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PropertySourceResolver {

    @Value("${ADMIN_LOGIN}") private String adminLogin;
    @Value("${ADMIN_PASSWORD}") private String adminPassword;

    public String getAdminLogin() {
        return adminLogin;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

}
