package com.ecommerce.controller;

import java.util.HashMap;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.JwtUtil;
import com.ecommerce.entity.User;
import com.ecommerce.service.CustomUserDetailsService;
import com.ecommerce.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private UserService userService;
	private CustomUserDetailsService userDetailsService;
	private AuthenticationManager authenticationManager;
	private JwtUtil jwt;
	
	public AuthController(UserService userService, CustomUserDetailsService userDetailsService,AuthenticationManager authenticationManager,JwtUtil jwt) {
		this.userService = userService;
		this.userDetailsService = userDetailsService;
		this.authenticationManager = authenticationManager;
		this.jwt = jwt;
	}
	
	@PostMapping
    public ResponseEntity<?> saveUser(@RequestBody User user){
    	return ResponseEntity.ok(userService.saveUser(user));
    }
	
	@PostMapping("/signin")
	public ResponseEntity<?> signin(@RequestBody User user){
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
		UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());
		
		String token = jwt.generateToken(userDetails);
		HashMap<String, Object> hm = new HashMap<>();
		hm.put("message","Sign in success");
		hm.put("token", token);
		return ResponseEntity.ok(hm);
	}
}
