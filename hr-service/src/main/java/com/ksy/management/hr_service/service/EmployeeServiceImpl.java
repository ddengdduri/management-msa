package com.ksy.management.hr_service.service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.HashMap;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ksy.management.domain.error.ErrorCode;
import com.ksy.management.hr_service.config.error.exception.CustomException;
import com.ksy.management.hr_service.domain.dto.RequestEmployeeDto;
import com.ksy.management.hr_service.domain.dto.ResponseEmployeeDto;
import com.ksy.management.hr_service.domain.dto.SearchEmployeeDto;
import com.ksy.management.hr_service.domain.entity.Department;
import com.ksy.management.hr_service.domain.entity.Employee;
import com.ksy.management.hr_service.domain.repository.DepartmentRepository;
import com.ksy.management.hr_service.domain.repository.EmployeeRepository;

import lombok.extern.slf4j.Slf4j;
import com.ksy.management.hr_service.client.UserClient;
import com.ksy.management.hr_service.client.dto.ResponseUserDto;

@Service
@Slf4j
@Transactional(readOnly = true)
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final UserClient userClient;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, 
                             DepartmentRepository departmentRepository, 
                             UserClient userClient) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.userClient = userClient;
    }

    @Override
    @Transactional
    public ResponseEmployeeDto registerEmployee(RequestEmployeeDto dto) {
   
        ResponseUserDto user = userClient.getUserById(dto.getUserId());

        Department dept = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND_DEPARTMENT));

        Employee emp = Employee.builder()
                .userId(user.getId()) 
                .employeeCode(dto.getEmployeeCode())
                .position(dto.getPosition())
                .department(dept)
                .resigned(false)
                .build();

        Employee savedEmp = employeeRepository.save(emp);
        return toResponse(savedEmp, user); // user 정보를 함께 전달
    }

    @Override
    @Transactional
    public void resignEmployee(Long employeeId) {
        Employee emp = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND_EMPLOYEE));
        emp.resign();
        employeeRepository.save(emp);
    }

    // @Transactional(readOnly = true)
    // public Page<ResponseEmployeeDto> getEmployeesBySearch(SearchEmployeeDto dto) {
    //     Page<Employee> employees = employeeRepository.findAllBySearch(dto, false);

    //     List<ResponseEmployeeDto> dtos = employees.getContent().stream()
    //             .map(this::toResponse) // ❌ 100개면 100번 API 호출
    //             .collect(Collectors.toList());

    //     return new PageImpl<>(dtos, employees.getPageable(), employees.getTotalElements());
    // }

    // private ResponseEmployeeDto toResponse(Employee emp) {
    //     ResponseUserDto user = userClient.getUserById(emp.getUserId());

    //     return ResponseEmployeeDto.builder()
    //             .id(emp.getId())
    //             .userId(emp.getUserId())
    //             .username(user.getName())
    //             .email(user.getEmail())
    //             .employeeCode(emp.getEmployeeCode())
    //             .departmentName(emp.getDepartment().getName())
    //             .position(emp.getPosition())
    //             .resigned(emp.isResigned())
    //             .build();
    // }

    @Override
    @Transactional(readOnly = true)
    public Page<ResponseEmployeeDto> getEmployeesBySearch(SearchEmployeeDto dto) {
        Page<Employee> employees = employeeRepository.findAllBySearch(dto, false);
        List<Long> userIds = employees.getContent().stream()
                .map(Employee::getUserId)
                .distinct()
                .collect(Collectors.toList());
        
        Map<Long, ResponseUserDto> userMap = new HashMap<>();
        if (!userIds.isEmpty()) {
            try {
                List<ResponseUserDto> users = userClient.getUsersByIds(userIds);
                for (ResponseUserDto user : users) {
                    if (user != null && user.getId() != null) {
                        userMap.put(user.getId(), user);
                    }
                }
            } catch (Exception e) {
                log.error("Failed to fetch user information: {}", e.getMessage());
            }
        }

        List<ResponseEmployeeDto> dtos = employees.getContent().stream()
                .map(emp -> toResponse(emp, userMap.get(emp.getUserId())))
                .collect(Collectors.toList());

        return new PageImpl<>(dtos, employees.getPageable(), employees.getTotalElements());
    }
    
    @Override
    @Transactional(readOnly = true)
    public ResponseEmployeeDto getEmployeeById(Long employeeId) {
        Employee emp = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND_EMPLOYEE));
    
        ResponseUserDto user = userClient.getUserById(emp.getUserId());
    
        return toResponse(emp, user);
    }

    private ResponseEmployeeDto toResponse(Employee emp, ResponseUserDto user) {
        return ResponseEmployeeDto.builder()
                .id(emp.getId())
                .userId(emp.getUserId())
                .username(user != null ? user.getName() : "Unknown")
                .email(user != null ? user.getEmail() : "")
                .employeeCode(emp.getEmployeeCode())
                .departmentName(emp.getDepartment().getName())
                .position(emp.getPosition())
                .resigned(emp.isResigned())
                .resignedDate(emp.getResignedDate())
                .build();
    }
}