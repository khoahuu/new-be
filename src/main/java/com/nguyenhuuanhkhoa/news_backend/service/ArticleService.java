package com.nguyenhuuanhkhoa.news_backend.service;

import java.util.List;
import java.util.Optional;

import com.nguyenhuuanhkhoa.news_backend.entity.Article;

public interface ArticleService {
    List<Article> getAllArticles();
    Optional<Article> getArticleById(Long id);
    Article createArticle(Article article);
    Article updateArticle(Long id, Article article);
    void deleteArticle(Long id);
}

