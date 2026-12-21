package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.ChargingDto;


@FeignClient(name="charging-session-service", dismiss404 = true)

public interface ChargingClient {
	@GetMapping("/charging/{id}")
	public ChargingDto findById(@PathVariable Long id);
}
