package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Slot;

public interface SlotDao  extends JpaRepository<Slot, Long>{

	
}
