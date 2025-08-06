package com.instagram.instagram.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.instagram.instagram.Entities.User;
import com.instagram.instagram.Models.Message;
import com.instagram.instagram.Services.UserService;
@RestController
@CrossOrigin
public class UserController {
	@Autowired
	private UserService userService;
	
	@PostMapping("/create")
	public Message Create(@RequestBody User user) {
//		System.out.println("Test");
		userService.CreateUser(user);
		Message message=Message.builder().message("Account Created").description("Your are Registered Sucessfully").status(HttpStatus.CREATED).build();
		return message;
	}
}
