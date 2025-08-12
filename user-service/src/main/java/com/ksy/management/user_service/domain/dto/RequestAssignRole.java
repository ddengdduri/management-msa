package com.ksy.management.user_service.domain.dto;

import com.ksy.management.user_service.domain.constant.RoleEnum;

import lombok.Getter;

@Getter
public class RequestAssignRole {
    private RoleEnum role;
}