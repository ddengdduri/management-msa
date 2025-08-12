package com.ksy.management.user_service.domain.dto;

import com.ksy.management.domain.dto.RequestDto;

import lombok.Getter;

@Getter
public class RequestRoleDto extends RequestDto {
    private Long id;
    private String name;
    private String description;
}
