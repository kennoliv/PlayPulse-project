package com.playpulse.service;

import java.util.Optional; 
import org.springframework.stereotype.Service;
import com.playpulse.model.User;
import com.playpulse.repository.UserRepository;


@Service

public class UserService {
	private final UserRepository userRepository;
	
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	
	// method for registering/saving a user
	public User registerUser(User user) {
		return userRepository.save(user);
	}
	
	
	// Username validation
	public boolean usernameExists(String username) {
		return userRepository.existsByUsername(username);
	}
	public Optional<User> findByUsername(String username) {
		return userRepository.findByUsername(username);
	}
}