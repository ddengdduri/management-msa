package com.ksy.management.user_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ksy.management.user_service.domain.dto.RequestAssignRole;
import com.ksy.management.user_service.domain.dto.RequestUserDto;
import com.ksy.management.user_service.domain.dto.ResponseUserDto;
import com.ksy.management.user_service.domain.dto.ResponseUserRole; 
import com.ksy.management.user_service.service.UserService;

@RestController
@RequestMapping("/users")
public class UserCtrl {

    private final UserService userService;

    public UserCtrl(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<ResponseUserDto> registerUser(@RequestBody RequestUserDto dto) {
        ResponseUserDto response = userService.register(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseUserDto> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping("/batch")
    public ResponseEntity<List<ResponseUserDto>> getUsersByIds(@RequestParam("ids") List<Long> ids) {
        List<ResponseUserDto> users = userService.getUsersByIds(ids);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}/roles")
    public ResponseEntity<List<ResponseUserRole>> getUserRoles(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserRoles(id));
    }

    @PostMapping("/{id}/roles")
    public ResponseEntity<Void> assignRole(@PathVariable Long id, @RequestBody RequestAssignRole request) {
        userService.assignRole(id, request.getRole());
        return ResponseEntity.ok().build();
    }
}