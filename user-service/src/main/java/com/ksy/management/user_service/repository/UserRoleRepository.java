package com.ksy.management.user_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksy.management.user_service.domain.entity.UserRole;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
  List<UserRole> findByUserId(Long userId);
}
