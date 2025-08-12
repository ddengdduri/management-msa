package com.ksy.management.hr_service.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ksy.management.hr_service.domain.dto.RequestEmployeeDto;
import com.ksy.management.hr_service.domain.dto.ResponseEmployeeDto;
import com.ksy.management.hr_service.domain.dto.SearchEmployeeDto;
import com.ksy.management.hr_service.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeCtrl {
    private final EmployeeService employeeService;

    public EmployeeCtrl(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<ResponseEmployeeDto> register(@RequestBody RequestEmployeeDto requestEmployeeDto) {
        return ResponseEntity.ok(employeeService.registerEmployee(requestEmployeeDto));
    }

    @PutMapping("/{id}/resign")
    public ResponseEntity<Void> resign(@PathVariable Long id) {
        employeeService.resignEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseEmployeeDto> getEmployeeById(@PathVariable Long id) {
        ResponseEmployeeDto response = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<ResponseEmployeeDto>> getEmployees(@ModelAttribute SearchEmployeeDto searchDto) {
        return ResponseEntity.ok(employeeService.getEmployeesBySearch(searchDto));
    }
}
