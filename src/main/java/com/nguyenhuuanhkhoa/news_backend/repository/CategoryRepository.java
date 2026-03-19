package com.nguyenhuuanhkhoa.news_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nguyenhuuanhkhoa.news_backend.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
