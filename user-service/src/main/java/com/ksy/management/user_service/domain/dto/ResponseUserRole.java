package com.ksy.management.user_service.domain.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseUserRole {
    private String roleName;
    private LocalDate assignedDate;
}
