package com.info.springbootecommerceuser.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.info.springbootecommerceuser.entity.User;
import com.info.springbootecommerceuser.exception.UnauthorizedException;
import com.info.springbootecommerceuser.repo.UserRepository;

@Service
public class UserService {
   
	private UserRepository userRepo;
    private PasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepo, PasswordEncoder passwordEncoder) {
		this.userRepo = userRepo;
		this.passwordEncoder = passwordEncoder;
	}
	
	@Transactional
	public User registerUser(User user) {
		String encodedPassword = passwordEncoder.encode(user.getPassword());
		user.setPassword(encodedPassword);
		return userRepo.save(user);
	} 
	
	public User authenticateUser(User user){
		//System.out.println("This is the email of the user : "+user.getEmail());
		User dbUser = userRepo.findByEmail(user.getEmail()).orElseThrow(()->new UnauthorizedException("Unauthorized ! Invalid Email Id"));
		if(!passwordEncoder.matches(user.getPassword(), dbUser.getPassword()))
			throw new UnauthorizedException("Unauthorized | Invalid password");
		return dbUser;
	}
}
