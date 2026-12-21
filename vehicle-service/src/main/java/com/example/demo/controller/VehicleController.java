package com.example.demo.controller;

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

import com.example.demo.client.UserClient;
import com.example.demo.dao.VehicleDao;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Vehicle;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

	private final UserClient userClient;
	private final VehicleDao vehicleDao;
	public VehicleController(UserClient userClient, VehicleDao vehicleDao) {
		super();
		this.userClient = userClient;
		this.vehicleDao = vehicleDao;
	}
	

	@PostMapping
	public ResponseEntity<?> create(@RequestBody Vehicle vehicle){
		
		UserDto userDto = userClient.findById(vehicle.getUserId());
		if(userDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found "+ vehicle.getUserId());
		}
		
		return ResponseEntity.ok(vehicleDao.save(vehicle));
	}

	@GetMapping
	public ResponseEntity<List<Vehicle>> getAll(){
		return ResponseEntity.ok(vehicleDao.findAll());
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Vehicle> findById(@PathVariable Long id){
		if(!vehicleDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(vehicleDao.findById(id).orElse(null));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Vehicle vehicle){
		if(!vehicleDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("vehicle not found ");
		}
		
		UserDto userDto = userClient.findById(vehicle.getUserId());
		if(userDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found "+ vehicle.getUserId());
		}
		
		vehicle.setId(id);
		return ResponseEntity.ok(vehicleDao.save(vehicle));
	}
	
	@DeleteMapping("/{id}")
	public  ResponseEntity<?> delete(@PathVariable Long id){
		if(!vehicleDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("vehicle not found");
		}
		
		
		vehicleDao.deleteById(id);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("user delete");
	}
}
