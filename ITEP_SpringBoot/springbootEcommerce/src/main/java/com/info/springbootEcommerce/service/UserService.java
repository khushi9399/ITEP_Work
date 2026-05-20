package com.info.springbootEcommerce.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.info.springbootEcommerce.entity.User;
import com.info.springbootEcommerce.exception.UnauthorizedException;
import com.info.springbootEcommerce.repo.UserRepository;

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
