package com.info.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.info.entity.User;
import com.info.repo.UserRepository;

@Service
public class UserService {
	
	   private final UserRepository userRepo;
	    private final BCryptPasswordEncoder encoder;

	    @Autowired
	    public UserService(UserRepository userRepo, BCryptPasswordEncoder encoder) {
	        this.userRepo = userRepo;
	        this.encoder = encoder;
	    }
	    
	    public User register(User user) {

	        user.setPassword(encoder.encode(user.getPassword()));

	        return userRepo.save(user);
	    }
	    
	    
	    public String login(String username, String password) {

	        User user = userRepo.findByUsername(username)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        if (encoder.matches(password, user.getPassword())) {
	            return "Login Successful";
	        } else {
	            throw new RuntimeException("Invalid Password");
	        }
	    }
}
