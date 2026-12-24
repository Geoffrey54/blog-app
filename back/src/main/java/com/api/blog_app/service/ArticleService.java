package com.api.blog_app.service;

import com.api.blog_app.entity.Article;
import com.api.blog_app.exception.NoArticleException;
import com.api.blog_app.exception.NoArticleSlugException;
import com.api.blog_app.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.*;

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
        List<Article> articles = articleRepository.findAll();
        articles.sort((a, b) -> a.getDateCreation().isEqual(b.getDateCreation()) ? 0 :  a.getDateCreation().isBefore(b.getDateCreation()) ? 1 : -1);
        List<Article> ArticlesFiltered = articles.stream().filter(Article::getPublie).toList();
        return ArticlesFiltered;
    }

    public Article searchBySlug(String slug){
        Optional<Article> articleSlug = articleRepository.findBySlug(slug);
        articleSlug.filter(Article::getPublie);
        return  articleSlug.orElseThrow(() -> new NoArticleSlugException(slug));
    }
}
