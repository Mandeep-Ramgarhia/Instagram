package com.instagram.instagram.Services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.instagram.instagram.Entities.User;
import com.instagram.instagram.Repositories.UserRepository;
@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public void CreateUser(User user) {
		//Write logics
		userRepository.save(user);
//		System.out.println("User Created and Saved"); 
	}
}
