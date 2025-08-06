package com.instagram.instagram.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.instagram.instagram.Entities.Like;
import com.instagram.instagram.Services.LikeService;
@RestController
public class LikeController {
	@Autowired
	private LikeService likeService;
	
	@PostMapping("/like")
	public String createLike(@RequestBody Like like) {
		likeService.generateLike(like);
		return "Like is Created";
	}
	

}
