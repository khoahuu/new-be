package com.nguyenhuuanhkhoa.news_backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nguyenhuuanhkhoa.news_backend.entity.StaffAccount;
import com.nguyenhuuanhkhoa.news_backend.service.StaffAccountService;

@RestController
@RequestMapping("/api/staff-accounts")
public class StaffAccountController {

    private final StaffAccountService staffAccountService;

    public StaffAccountController(StaffAccountService staffAccountService) {
        this.staffAccountService = staffAccountService;
    }

    @GetMapping
    public List<StaffAccount> getAllStaffAccounts() {
        return staffAccountService.getAllStaffAccounts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StaffAccount> getStaffAccountById(@PathVariable Long id) {
        return staffAccountService.getStaffAccountById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<StaffAccount> getStaffAccountByUsername(@PathVariable String username) {
        return staffAccountService.getStaffAccountByUsername(username)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public StaffAccount createStaffAccount(@RequestBody StaffAccount staffAccount) {
        return staffAccountService.createStaffAccount(staffAccount);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StaffAccount> updateStaffAccount(@PathVariable Long id, @RequestBody StaffAccount staffAccount) {
        try {
            StaffAccount updated = staffAccountService.updateStaffAccount(id, staffAccount);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStaffAccount(@PathVariable Long id) {
        staffAccountService.deleteStaffAccount(id);
        return ResponseEntity.noContent().build();
    }
}
