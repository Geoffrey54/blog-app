package com.api.blog_app.repository;

import com.api.blog_app.entity.Admin;
import com.api.blog_app.record.AdminRecord;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<AdminRecord> findByLogin(String login);
}
