package com.ksy.management.hr_service.domain.repository;

import org.springframework.data.domain.Page;

import com.ksy.management.hr_service.domain.dto.SearchEmployeeDto;
import com.ksy.management.hr_service.domain.entity.Employee;

public interface EmployeeCustomRepository {
  Page<Employee> findAllBySearch(SearchEmployeeDto dto, boolean resigned);
}
