package com.ksy.management.hr_service.domain.dto;

import com.ksy.management.domain.constant.Position;
import com.ksy.management.domain.dto.RequestDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SearchEmployeeDto extends RequestDto {
    private String departmentName;
    private Position position;
    private String userName;
}

