package com.nguyenhuuanhkhoa.news_backend.service;

import java.util.List;
import java.util.Optional;

import com.nguyenhuuanhkhoa.news_backend.entity.StaffAccount;

public interface StaffAccountService {
    List<StaffAccount> getAllStaffAccounts();
    Optional<StaffAccount> getStaffAccountById(Long id);
    Optional<StaffAccount> getStaffAccountByUsername(String username);
    StaffAccount createStaffAccount(StaffAccount staffAccount);
    StaffAccount updateStaffAccount(Long id, StaffAccount staffAccount);
    void deleteStaffAccount(Long id);
}
