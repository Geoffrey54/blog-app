package com.api.blog_app.controller;

import com.api.blog_app.entity.Article;
import com.api.blog_app.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/blog/api")
public class BlogRestController {

    private final ArticleService articleService;

    @Autowired
    public BlogRestController(ArticleService articleService){
        this.articleService = articleService;
    }

    @GetMapping("/detail/{id}")
    public Article getArticle(@PathVariable Long id){
        return articleService.searchByArticle(id);
    }

    @GetMapping("/articles")
    public List<Article> getAllArticle(){
        return articleService.searchAll();
    }

    @GetMapping("/article/{slug}")
    public Article getArticle(@PathVariable String slug){
        return articleService.searchBySlug(slug);
    }

}
