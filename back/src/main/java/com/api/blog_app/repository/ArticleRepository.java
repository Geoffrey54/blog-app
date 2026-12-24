package com.api.blog_app.repository;

import com.api.blog_app.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    @Override
    Optional<Article> findById(Long aLong);

    List<Article> findAll();

    Optional<Article> findBySlug(String slug);
}
