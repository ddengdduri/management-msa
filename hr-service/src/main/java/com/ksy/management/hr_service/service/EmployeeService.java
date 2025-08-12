package com.ksy.management.hr_service.service;

import org.springframework.data.domain.Page;

import com.ksy.management.hr_service.domain.dto.RequestEmployeeDto;
import com.ksy.management.hr_service.domain.dto.ResponseEmployeeDto;
import com.ksy.management.hr_service.domain.dto.SearchEmployeeDto;

public interface EmployeeService {
    ResponseEmployeeDto registerEmployee(RequestEmployeeDto dto);

    void resignEmployee(Long employeeId);

    Page<ResponseEmployeeDto> getEmployeesBySearch(SearchEmployeeDto dto);

    ResponseEmployeeDto getEmployeeById(Long id);
}
