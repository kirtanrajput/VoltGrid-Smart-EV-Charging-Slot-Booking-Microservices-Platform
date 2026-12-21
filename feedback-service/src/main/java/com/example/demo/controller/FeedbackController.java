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

import com.example.demo.client.ChargingClient;
import com.example.demo.client.StationClient;
import com.example.demo.client.UserClient;
import com.example.demo.dao.FeedbackDao;
import com.example.demo.dto.ChargingDto;
import com.example.demo.dto.StationDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Feedback;

@RestController
@RequestMapping("/feedback")

public class FeedbackController {

	private final FeedbackDao feedbackDao;
	
	private final UserClient userClient;
	private final StationClient stationClient;
	private final ChargingClient chargingClient;
	public FeedbackController(FeedbackDao feedbackDao, UserClient userClient, StationClient stationClient,
			ChargingClient chargingClient) {
		super();
		this.feedbackDao = feedbackDao;
		this.userClient = userClient;
		this.stationClient = stationClient;
		this.chargingClient = chargingClient;
	}
	

	@PostMapping
	public ResponseEntity<?> create(@RequestBody Feedback feedback){
		
		UserDto userDto = userClient.findById(feedback.getUserId());
		if(userDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found "+ feedback.getUserId());
		}
		ChargingDto chargingDto = chargingClient.findById(feedback.getChargingId());
		if(chargingDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("charging not found "+ feedback.getChargingId());
		}
		StationDto stationDto = stationClient.findById(feedback.getStationId());
		if(stationDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station not found "+ feedback.getStationId());
		}

		feedback.setFeedbackDate(LocalDate.now());
		return ResponseEntity.ok(feedbackDao.save(feedback));
	}

	@GetMapping
	public ResponseEntity<List<Feedback>> getAll(){
		return ResponseEntity.ok(feedbackDao.findAll());
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Feedback> findById(@PathVariable Long id){
		if(!feedbackDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(feedbackDao.findById(id).orElse(null));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Feedback feedback){
		if(!feedbackDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("billing not found");
		}
		
		UserDto userDto = userClient.findById(feedback.getUserId());
		if(userDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found "+ feedback.getUserId());
		}
		
		ChargingDto chargingDto = chargingClient.findById(feedback.getChargingId());
		if(chargingDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("charging not found "+ feedback.getChargingId());
		}
		
		StationDto stationDto = stationClient.findById(feedback.getStationId());
		if(stationDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station not found "+ feedback.getStationId());
		}
		
		feedback.setId(id);
		feedback.setFeedbackDate(LocalDate.now());
		return ResponseEntity.ok(feedbackDao.save(feedback));
	}
	
	@DeleteMapping("/{id}")
	public  ResponseEntity<?> delete(@PathVariable Long id){
		if(!feedbackDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("billing not found");
		}
		
		
		feedbackDao.deleteById(id);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("billing delete");
	}
	
	
}
