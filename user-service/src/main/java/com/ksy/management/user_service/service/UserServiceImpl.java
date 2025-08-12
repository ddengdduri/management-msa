package com.ksy.management.user_service.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ksy.management.user_service.domain.constant.RoleEnum;
import com.ksy.management.user_service.domain.dto.RequestUserDto;
import com.ksy.management.user_service.domain.dto.ResponseUserDto;
import com.ksy.management.user_service.domain.dto.ResponseUserRole;
import com.ksy.management.user_service.domain.entity.Role;  
import com.ksy.management.user_service.domain.entity.User;
import com.ksy.management.user_service.domain.entity.UserRole;
import com.ksy.management.user_service.repository.RoleRepository;
import com.ksy.management.user_service.repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.modelMapper = new ModelMapper();
        configureModelMapper();
    }

    private void configureModelMapper() {
        try {
            this.modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setFieldMatchingEnabled(true)
                .setFieldAccessLevel(org.modelmapper.config.Configuration.AccessLevel.PRIVATE);

            // UserRole → ResponseUserRole 매핑 규칙
            this.modelMapper.addMappings(new PropertyMap<UserRole, ResponseUserRole>() {
                @Override
                protected void configure() {
                    try {
                        map().setRoleName(source.getRole().getName().name());
                        map().setAssignedDate(source.getAssignedDate());
                    } catch (Exception e) {
                        log.error("Error configuring ModelMapper mapping", e);
                    }
                }
            });
        } catch (Exception e) {
            log.error("Error configuring ModelMapper", e);
        }
    }

    @Override
    public ResponseUserDto register(RequestUserDto dto) {
        User user = modelMapper.map(dto, User.class);
        userRepository.save(user);
        return modelMapper.map(user, ResponseUserDto.class);
    }

    @Override
    public ResponseUserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return modelMapper.map(user, ResponseUserDto.class);
    }

    @Override
    public List<ResponseUserRole> getUserRoles(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        return user.getUserRoles().stream()
                .map(ur -> modelMapper.map(ur, ResponseUserRole.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void assignRole(Long userId, RoleEnum roleEnum) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Role role = roleRepository.findByName(roleEnum)
                .orElseThrow(() -> new EntityNotFoundException("Role not found"));

        user.addRole(role);
        userRepository.save(user);
    }

    public List<ResponseUserDto> getUsersByIds(List<Long> ids) {
        List<User> users = userRepository.findAllById(ids);
        return users.stream()
                .map(this::toResponseUserDto)
                .collect(Collectors.toList());
    }

    private ResponseUserDto toResponseUserDto(User user) {
        return modelMapper.map(user, ResponseUserDto.class);
    }

}