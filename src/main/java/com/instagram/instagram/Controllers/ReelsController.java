package com.instagram.instagram.Controllers;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.instagram.instagram.Entities.Reels;
import com.instagram.instagram.Models.Message;
import com.instagram.instagram.Services.ReelsService;
@RestController
public class ReelsController {
	@Autowired
	private ReelsService reelsService;
	@PostMapping("/reel")
	public Message reel(@RequestParam String userId, @RequestParam String description, @RequestParam String title, @RequestParam MultipartFile reel) throws IOException {
		System.out.println(reel.getContentType());
		
		if(reel.getContentType().equals("video/mp4")) {
			reelsService.createReel(userId,description,title,reel);
			Message message=Message.builder().message("Posted").description("Your reel has been Uploaded Sucessfully...").status(HttpStatus.CREATED).build();
			return message;
		}
		else {
			System.out.println("Content is not valid");
			Message message=Message.builder().message("Denied").description("Your reel has not uploaded...").status(HttpStatus.BAD_REQUEST).build();
			return message;
		}
		
	}
	
	@DeleteMapping("/reel/delete")
	public Message delete(@RequestParam UUID reelId) {
		reelsService.deleteReel(reelId);
		Message message=Message.builder().message("DELETED").description("Your reel has been deleted Sucessfully...").status(HttpStatus.OK).build();
		return message;
	}
	
	@GetMapping("/all-reels")
	public List<Reels> getReels() {
	return reelsService.getAllReels();
	}

}
