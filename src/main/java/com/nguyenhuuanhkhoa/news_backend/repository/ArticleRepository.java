package com.nguyenhuuanhkhoa.news_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nguyenhuuanhkhoa.news_backend.entity.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}

