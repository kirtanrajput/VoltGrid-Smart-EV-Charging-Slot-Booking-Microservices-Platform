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

import com.example.demo.dao.UserDao;
import com.example.demo.model.User;

@RestController
@RequestMapping("/user")
public class UserController {

	private final UserDao userDao;

	public UserController(UserDao userDao) {
		super();
		this.userDao = userDao;
	}
	
	@PostMapping
	public ResponseEntity<User> create(@RequestBody User user){
		return ResponseEntity.ok(userDao.save(user));
	}

	@GetMapping
	public ResponseEntity<List<User>> getAll(){
		return ResponseEntity.ok(userDao.findAll());
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<User> findById(@PathVariable Long id){
		if(!userDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(userDao.findById(id).orElse(null));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Long id,@RequestBody User user){
		if(!userDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found");
		}
		user.setId(id);
		return ResponseEntity.ok(userDao.save(user));
	}
	
	@DeleteMapping("/{id}")
	public  ResponseEntity<?> delete(@PathVariable Long id){
		if(!userDao.existsById(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found");
		}
		userDao.deleteById(id);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("user delete");
	}
}
