package com.ksy.management.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksy.management.user_service.domain.entity.User;

public interface UserRepository extends JpaRepository<User, Long>, UserCustomRepository {}