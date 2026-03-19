package com.nguyenhuuanhkhoa.news_backend.service;

import java.util.List;
import java.util.Optional;

import com.nguyenhuuanhkhoa.news_backend.entity.Category;

public interface CategoryService {
    List<Category> getAllCategories();
    Optional<Category> getCategoryById(Long id);
    Category createCategory(Category category);
    Category updateCategory(Long id, Category category);
    void deleteCategory(Long id);
}
