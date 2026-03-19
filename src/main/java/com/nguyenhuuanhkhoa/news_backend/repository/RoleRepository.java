package com.nguyenhuuanhkhoa.news_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nguyenhuuanhkhoa.news_backend.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
