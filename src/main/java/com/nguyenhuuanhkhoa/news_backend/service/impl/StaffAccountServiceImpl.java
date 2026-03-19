package com.nguyenhuuanhkhoa.news_backend.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.nguyenhuuanhkhoa.news_backend.entity.StaffAccount;
import com.nguyenhuuanhkhoa.news_backend.repository.StaffAccountRepository;
import com.nguyenhuuanhkhoa.news_backend.service.StaffAccountService;

@Service
public class StaffAccountServiceImpl implements StaffAccountService {

    private final StaffAccountRepository staffAccountRepository;

    public StaffAccountServiceImpl(StaffAccountRepository staffAccountRepository) {
        this.staffAccountRepository = staffAccountRepository;
    }

    @Override
    public List<StaffAccount> getAllStaffAccounts() {
        return staffAccountRepository.findAll();
    }

    @Override
    public Optional<StaffAccount> getStaffAccountById(Long id) {
        return staffAccountRepository.findById(id);
    }

    @Override
    public Optional<StaffAccount> getStaffAccountByUsername(String username) {
        return staffAccountRepository.findByUsername(username);
    }

    @Override
    public StaffAccount createStaffAccount(StaffAccount staffAccount) {
        return staffAccountRepository.save(staffAccount);
    }

    @Override
    public StaffAccount updateStaffAccount(Long id, StaffAccount staffAccount) {
        return staffAccountRepository.findById(id)
                .map(existing -> {
                    existing.setUsername(staffAccount.getUsername());
                    existing.setPassword(staffAccount.getPassword());
                    existing.setFullName(staffAccount.getFullName());
                    existing.setRoles(staffAccount.getRoles());
                    return staffAccountRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("StaffAccount not found with id " + id));
    }

    @Override
    public void deleteStaffAccount(Long id) {
        staffAccountRepository.deleteById(id);
    }
}

