package com.api.blog_app.initializer;

import com.api.blog_app.entity.Admin;
import com.api.blog_app.record.AdminRecord;
import com.api.blog_app.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;
    @Value("${ADMIN_LOGIN}")
    private String login;
    @Value("${ADMIN_PASSWORD}")
    private String password;
    AdminRepository adminRepository;

    AdminInitializer(PasswordEncoder passwordEncoder, AdminRepository adminRepository){
        this.passwordEncoder = passwordEncoder;
        this.adminRepository = adminRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Optional<AdminRecord> admin = this.adminRepository.findByLogin(this.login);
        if(admin.isEmpty()){
            Admin adminS = new Admin();
            adminS.setLogin(this.login);
            adminS.setPassword(passwordEncoder.encode(this.password));
            this.adminRepository.save(adminS);
        }
    }
}
