package com.ksy.management.hr_service.domain.dto;

import java.time.LocalDate;

import com.ksy.management.domain.constant.Position;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseEmployeeDto {
    private Long id;
    private String employeeCode;
    private Position position;
    private String departmentName;
    private Long userId;
    private String username;
    private String email;
    private boolean resigned;
    private LocalDate resignedDate;
}
