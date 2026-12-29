package com.api.blog_app.controller;

import com.api.blog_app.record.AdminRecord;
import com.api.blog_app.repository.AdminRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/blog/api")
public class LoginController {

    private final AdminRepository adminRepository;

    public LoginController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @PostMapping("/login")
    public String login(@RequestBody AdminRecord adminRecord){
        System.out.println("adminRecord.login():"+adminRecord.login());
        return "";
    }
}
