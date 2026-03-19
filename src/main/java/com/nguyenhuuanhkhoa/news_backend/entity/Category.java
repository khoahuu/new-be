package com.nguyenhuuanhkhoa.news_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Một category có nhiều bài viết
    @OneToMany(mappedBy = "category")
    private Set<Article> articles;
}

