package com.ksy.management.hr_service.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksy.management.hr_service.domain.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}