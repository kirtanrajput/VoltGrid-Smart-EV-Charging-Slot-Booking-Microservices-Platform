package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.StationClient;
import com.example.demo.client.UserClient;
import com.example.demo.client.VehicleClient;
import com.example.demo.dao.SlotDao;
import com.example.demo.dto.StationDto;
import com.example.demo.dto.UserDto;
import com.example.demo.dto.VehicleDto;
import com.example.demo.model.Slot;

@RestController
@RequestMapping("/slot")
public class SlotController {

	final private SlotDao slotDao;
	final private UserClient userClient;
	final private VehicleClient vehicleClient;
	final private StationClient stationClient;
	
	

public SlotController(SlotDao slotDao, UserClient userClient, VehicleClient vehicleClient,
			StationClient stationClient) {
		super();
		this.slotDao = slotDao;
		this.userClient = userClient;
		this.vehicleClient = vehicleClient;
		this.stationClient = stationClient;
	}

@PostMapping
public ResponseEntity<?> create(@RequestBody Slot slot){
	
	UserDto userDto = userClient.findById(slot.getUserId());
	if(userDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found "+ slot.getUserId());
	}
	VehicleDto vehicleDto = vehicleClient.findById(slot.getVehicleId());
	if(vehicleDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("vehicle ot found "+ slot.getVehicleId());
	}
	StationDto stationDto = stationClient.findById(slot.getStationId());
	if(stationDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station not found "+ slot.getStationId());
	}
	
	slot.setBookingDate(LocalDate.now());
	return ResponseEntity.ok(slotDao.save(slot));
}

@GetMapping
public ResponseEntity<List<Slot>> getAll(){
	return ResponseEntity.ok(slotDao.findAll());
}


@GetMapping("/{id}")
public ResponseEntity<Slot> findById(@PathVariable Long id){
	if(!slotDao.existsById(id)) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
	return ResponseEntity.ok(slotDao.findById(id).orElse(null));
}

@PutMapping("/{id}")
public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Slot slot){
	if(!slotDao.existsById(id)) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station not found");
	}
	
	
	UserDto userDto = userClient.findById(slot.getUserId());
	if(userDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found "+ slot.getUserId());
	}
	VehicleDto vehicleDto = vehicleClient.findById(slot.getVehicleId());
	if(vehicleDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("vehicle not found "+ slot.getVehicleId());
	}
	StationDto stationDto = stationClient.findById(slot.getStationId());
	if(stationDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station not found "+ slot.getStationId());
	}
	
	slot.setId(id);

	slot.setBookingDate(LocalDate.now());
	return ResponseEntity.ok(slotDao.save(slot));
}

@DeleteMapping("/{id}")
public  ResponseEntity<?> delete(@PathVariable Long id){
	if(!slotDao.existsById(id)) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("slot not found");
	}
	slotDao.deleteById(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("slot delete");
}
	
}
