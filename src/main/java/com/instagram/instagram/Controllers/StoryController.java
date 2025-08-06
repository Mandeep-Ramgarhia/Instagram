package com.instagram.instagram.Controllers;

import java.io.IOException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


import com.instagram.instagram.Models.Message;
import com.instagram.instagram.Services.StoryService;

@RestController
public class StoryController {
	
	@Autowired
	private StoryService storyService;
	
	@PostMapping("/story/create")
	public Message createStory(@RequestParam String userId, String postId, MultipartFile contentType, String text) throws IOException {
		storyService.createStory(userId, postId, contentType,text);
		Message message=Message.builder().description("Your Story has been Uploaded").message("Successfully Uploaded").status(HttpStatus.CREATED).build();
		return message;
	}
	
	@DeleteMapping("/story/delete")
	public Message deleteStory(@RequestParam UUID DeleteId) {
		storyService.deleteStory(DeleteId);
		Message message=Message.builder().description("Your Story has been deleted.").message("DELETED").status(HttpStatus.OK).build();
		return message;
	}
	
}
