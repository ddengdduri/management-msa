package com.ksy.management.hr_service.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksy.management.hr_service.domain.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>, EmployeeCustomRepository {
  boolean existsByUserId(Long userId);
}