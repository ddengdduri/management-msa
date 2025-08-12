package com.ksy.management.hr_service.client;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.ksy.management.hr_service.client.dto.ResponseUserDto;

@FeignClient(name = "user-service", url = "${user-service.url}")
public interface UserClient {
    
    @GetMapping("/users/{id}")
    ResponseUserDto getUserById(@PathVariable Long id);
    
    @GetMapping("/users/batch")
    List<ResponseUserDto> getUsersByIds(@RequestParam("ids") List<Long> ids);
}
