package com.ksy.management.user_service.service;

import java.util.List;

import com.ksy.management.user_service.domain.constant.RoleEnum;
import com.ksy.management.user_service.domain.dto.RequestUserDto;
import com.ksy.management.user_service.domain.dto.ResponseUserDto;  
import com.ksy.management.user_service.domain.dto.ResponseUserRole;

public interface UserService {
  List<ResponseUserRole> getUserRoles(Long userId);
  void assignRole(Long userId, RoleEnum roleEnum);
  ResponseUserDto register(RequestUserDto dto);
  ResponseUserDto getUserById(Long id);
  List<ResponseUserDto> getUsersByIds(List<Long> ids);
}
