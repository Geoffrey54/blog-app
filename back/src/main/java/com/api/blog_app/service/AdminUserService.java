package com.api.blog_app.service;

import com.api.blog_app.entity.Admin;
import com.api.blog_app.repository.AdminRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminUserService implements UserDetailsService {

    AdminRepository adminRepository;

    AdminUserService(AdminRepository adminRepository){
        this.adminRepository = adminRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String admin) throws UsernameNotFoundException {

        Optional<Admin> Oadmin = this.adminRepository.findByLogin(admin);
        Oadmin.orElseThrow(() -> new UsernameNotFoundException("Admin not found"));
        System.out.println("Oadmin.get().getPassword()" + Oadmin.get().getPassword());
        UserDetails ud = User.withUsername(Oadmin.get().getLogin()).password(Oadmin.get().getPassword()).build();
        return ud;
    }
}