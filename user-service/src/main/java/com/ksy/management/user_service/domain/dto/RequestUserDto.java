package com.ksy.management.user_service.domain.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ksy.management.domain.dto.RequestDto;
import lombok.Getter;

@Getter
public class RequestUserDto extends RequestDto {
    private Long id;
    private String name;
    private String email;
    private String password;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createDate;
}
