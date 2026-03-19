package com.nguyenhuuanhkhoa.news_backend.service;

import java.util.List;
import java.util.Optional;

import com.nguyenhuuanhkhoa.news_backend.entity.Role;

public interface RoleService {
    List<Role> getAllRoles();
    Optional<Role> getRoleById(Long id);
    Role createRole(Role role);
    Role updateRole(Long id, Role role);
    void deleteRole(Long id);
}

