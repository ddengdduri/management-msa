package com.ksy.management.user_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksy.management.user_service.domain.constant.RoleEnum;
import com.ksy.management.user_service.domain.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
  Optional<Role> findByName(RoleEnum name);
}
