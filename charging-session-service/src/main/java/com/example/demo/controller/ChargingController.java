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

import com.example.demo.client.SlotClient;
import com.example.demo.client.StationClient;
import com.example.demo.client.VehicleClient;
import com.example.demo.dao.ChargingDao;
import com.example.demo.dto.SlotDto;
import com.example.demo.dto.StationDto;
import com.example.demo.dto.VehicleDto;
import com.example.demo.model.Charging;


@RestController
@RequestMapping("/charging")

public class ChargingController {

	private final ChargingDao chargingDao;

	private final VehicleClient vehicleClient;
	

	private final StationClient stationClient;
	

	private final SlotClient slotClient;
	
	
	

public ChargingController(ChargingDao chargingDao, VehicleClient vehicleClient, StationClient stationClient,
			SlotClient slotClient) {
		super();
		this.chargingDao = chargingDao;
		this.vehicleClient = vehicleClient;
		this.stationClient = stationClient;
		this.slotClient = slotClient;
	}

@PostMapping
public ResponseEntity<?> create(@RequestBody Charging charging){
	
	SlotDto slotDto= slotClient.findById(charging.getSlotId());
	if(slotDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("slot not found "+ charging.getSlotId());
	}
	VehicleDto vehicleDto = vehicleClient.findById(charging.getVehicleId());
	if(vehicleDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vehicle not found "+ charging.getVehicleId());
	}
	StationDto stationDto = stationClient.findById(charging.getStationId());
	if(stationDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station not found "+ charging.getStationId());
	}
	
	return ResponseEntity.ok(chargingDao.save(charging));
}

@GetMapping
public ResponseEntity<List<Charging>> getAll(){
	return ResponseEntity.ok(chargingDao.findAll());
}


@GetMapping("/{id}")
public ResponseEntity<Charging> findById(@PathVariable Long id){
	if(!chargingDao.existsById(id)) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
	return ResponseEntity.ok(chargingDao.findById(id).orElse(null));
}

@PutMapping("/{id}")
public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Charging charging){
	if(!chargingDao.existsById(id)) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("charging not found");
	}
	
	
	SlotDto slotDto = slotClient.findById(charging.getSlotId());
	if(slotDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("slot not found "+ charging.getSlotId());
	}
	VehicleDto vehicleDto = vehicleClient.findById(charging.getVehicleId());
	if(vehicleDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vehicle not found "+ charging.getVehicleId());
	}
	StationDto stationDto = stationClient.findById(charging.getStationId());
	if(stationDto==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station not found "+ charging.getStationId());
	}
	
	charging.setId(id);

	
	return ResponseEntity.ok(chargingDao.save(charging));
}

@DeleteMapping("/{id}")
public  ResponseEntity<?> delete(@PathVariable Long id){
	if(!chargingDao.existsById(id)) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("charging not found");
	}
	chargingDao.deleteById(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("charging delete");
}
	
}
