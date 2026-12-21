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

import com.example.demo.dao.StationDao;
import com.example.demo.model.Station;

@RestController
@RequestMapping("/station")
public class StationController {
private final StationDao stationDao;

public StationController(StationDao stationDao) {
	super();
	this.stationDao = stationDao;
}
@PostMapping
public ResponseEntity<Station> create(@RequestBody Station station){
	return ResponseEntity.ok(stationDao.save(station));
}

@GetMapping
public ResponseEntity<List<Station>> getAll(){
	return ResponseEntity.ok(stationDao.findAll());
}


@GetMapping("/{id}")
public ResponseEntity<Station> findById(@PathVariable Long id){
	if(!stationDao.existsById(id)) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
	return ResponseEntity.ok(stationDao.findById(id).orElse(null));
}

@PutMapping("/{id}")
public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Station station){
	if(!stationDao.existsById(id)) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station not found");
	}
	station.setId(id);
	return ResponseEntity.ok(stationDao.save(station));
}

@DeleteMapping("/{id}")
public  ResponseEntity<?> delete(@PathVariable Long id){
	if(!stationDao.existsById(id)) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station not found");
	}
	stationDao.deleteById(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("station delete");
}


}
