package com.nguyenhuuanhkhoa.news_backend.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.nguyenhuuanhkhoa.news_backend.entity.Article;
import com.nguyenhuuanhkhoa.news_backend.repository.ArticleRepository;
import com.nguyenhuuanhkhoa.news_backend.service.ArticleService;

@Service
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleServiceImpl(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @Override
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    @Override
    public Optional<Article> getArticleById(Long id) {
        return articleRepository.findById(id);
    }

    @Override
    public Article createArticle(Article article) {
        article.setCreatedAt(java.time.LocalDateTime.now());
        return articleRepository.save(article);
    }

    @Override
    public Article updateArticle(Long id, Article article) {
        return articleRepository.findById(id)
                .map(existing -> {
                    existing.setTitle(article.getTitle());
                    existing.setContent(article.getContent());
                    existing.setCategory(article.getCategory());
                    existing.setAuthor(article.getAuthor());
                    return articleRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Article not found with id " + id));
    }

    @Override
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }
}
