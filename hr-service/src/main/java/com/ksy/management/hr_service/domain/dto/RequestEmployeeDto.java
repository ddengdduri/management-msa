package com.ksy.management.hr_service.domain.dto;

import com.ksy.management.domain.constant.Position;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RequestEmployeeDto {
    private Long userId;
    private Long departmentId;
    private String employeeCode;
    private Position position;
}
