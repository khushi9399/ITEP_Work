package com.info.springbootEcommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.info.springbootEcommerce.dto.UserResponseDTO;
import com.info.springbootEcommerce.entity.User;
import com.info.springbootEcommerce.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {

	private UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	
	@PostMapping
	public ResponseEntity<UserResponseDTO> registerUser(@RequestBody User user){
		User dbUser = userService.registerUser(user);
		UserResponseDTO userDTO = new UserResponseDTO();
		userDTO.setEmail(dbUser.getEmail());
		userDTO.setId(dbUser.getId());
		userDTO.setUserName(dbUser.getUserName());
		return ResponseEntity.ok().body(userDTO);
	}
	
	@PostMapping("/login")
	public ResponseEntity<UserResponseDTO> authenticateUser(@RequestBody User user){
		User dbUser = userService.authenticateUser(user);
		UserResponseDTO userDTO = new UserResponseDTO();
		userDTO.setId(dbUser.getId());
		userDTO.setEmail(dbUser.getEmail());
		userDTO.setUserName(dbUser.getUserName());
		return ResponseEntity.ok().body(userDTO);
	}
	
	
}
