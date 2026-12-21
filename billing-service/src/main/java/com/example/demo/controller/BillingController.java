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
import com.example.demo.client.UserClient;
import com.example.demo.dao.BillingDao;
import com.example.demo.dto.ChargingDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Billing;

@RestController 
@RequestMapping("/billing")
public class BillingController {

	private final BillingDao billingDao;
	private final UserClient userClient;
	private final ChargingClient chargingClient;
	public BillingController(BillingDao billingDao, UserClient userClient, ChargingClient chargingClient) {
		super();
		this.billingDao = billingDao;
		this.userClient = userClient;
		this.chargingClient = chargingClient;
	}
	

	@PostMapping
	public ResponseEntity<?> create(@RequestBody Billing billing){
		
		UserDto userDto = userClient.findById(billing.getUserId());
		if(userDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found "+ billing.getUserId());
		}
		ChargingDto chargingDto = chargingClient.findById(billing.getCharginId());
		if(chargingDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("charging not found "+ billing.getCharginId());
		}

		billing.setBillingDate(LocalDate.now());
		return ResponseEntity.ok(billingDao.save(billing));
	}

	@GetMapping
	public ResponseEntity<List<Billing>> getAll(){
		return ResponseEntity.ok(billingDao.findAll());
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Billing> findById(@PathVariable Long id){
		if(!billingDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(billingDao.findById(id).orElse(null));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Billing billing){
		if(!billingDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("billing not found");
		}
		
		UserDto userDto = userClient.findById(billing.getUserId());
		if(userDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found "+ billing.getUserId());
		}
		
		ChargingDto chargingDto = chargingClient.findById(billing.getCharginId());
		if(chargingDto==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("charging not found "+ billing.getCharginId());
		}
		
		billing.setId(id);
		billing.setBillingDate(LocalDate.now());
		return ResponseEntity.ok(billingDao.save(billing));
	}
	
	@DeleteMapping("/{id}")
	public  ResponseEntity<?> delete(@PathVariable Long id){
		if(!billingDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("billing not found");
		}
		
		
		billingDao.deleteById(id);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("billing delete");
	}
}
