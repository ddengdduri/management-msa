package com.ksy.management.hr_service.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksy.management.hr_service.domain.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
} 