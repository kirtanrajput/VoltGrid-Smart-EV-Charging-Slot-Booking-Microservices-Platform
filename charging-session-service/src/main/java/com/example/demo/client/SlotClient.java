package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.SlotDto;

@FeignClient(name="slot-service", dismiss404 = true)
public interface SlotClient {
	@GetMapping("/slot/{id}")
	public SlotDto findById(@PathVariable Long id);
}
