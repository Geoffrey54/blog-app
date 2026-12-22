package com.api.blog_app.service;

import com.api.blog_app.entity.Article;
import com.api.blog_app.exception.NoArticleException;
import com.api.blog_app.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class ArticleService {
    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository){
        this.articleRepository = articleRepository;
    }

    public Article searchByArticle(long id){
        Optional<Article> reponse = articleRepository.findById(id);
        return reponse.orElseThrow(() -> new NoArticleException(id));
    }

    public List<Article> searchAll(){
        return articleRepository.findAll();
    }
}
