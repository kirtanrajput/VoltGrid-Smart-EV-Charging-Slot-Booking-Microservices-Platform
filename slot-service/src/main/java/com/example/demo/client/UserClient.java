package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.UserDto;


@FeignClient(name="user-service", dismiss404 = true)

public interface UserClient {
	@GetMapping("/user/{id}")
	public UserDto findById(@PathVariable Long id);
}
