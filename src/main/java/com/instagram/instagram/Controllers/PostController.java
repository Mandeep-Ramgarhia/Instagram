package com.instagram.instagram.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.instagram.instagram.Entities.Post;
import com.instagram.instagram.Models.Message;
import com.instagram.instagram.Services.PostService;

@RestController 
public class PostController {
	
	@Autowired
	private PostService postService;
	@PostMapping("/post")
	public Message createPost(@RequestBody Post post) {
		Message message= Message.builder().description("Your Post has been Updated").message("Posted").status(HttpStatus.ACCEPTED).build();
		postService.createPost(post);
		return message;
	}
}
