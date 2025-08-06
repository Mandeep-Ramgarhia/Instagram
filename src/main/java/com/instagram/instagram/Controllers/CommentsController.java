package com.instagram.instagram.Controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.instagram.instagram.Entities.Comments;
import com.instagram.instagram.Models.Message;
import com.instagram.instagram.Services.CommentsService;   

@RestController
public class CommentsController {
	
	@Autowired
	private CommentsService commentsService;
	
	@PostMapping("/comment")
	public Message createComments(@RequestBody Comments comments) {
		commentsService.generateComment(comments);
		Message message=Message.builder().description("Comment Created").message("Comment").status(HttpStatus.ACCEPTED).build();
		return message;
	}
	
	@DeleteMapping("/comment/delete")
	public Message deleteComments(UUID deleteId) {
		commentsService.deleteComment(deleteId);
		Message message=Message.builder().description("DELETED").message("Delete Sucessfully").status(HttpStatus.OK).build();
		return message;
	}
	 
	@GetMapping("/all-comments")
	public List<Comments> getAllComments(@RequestParam String postId ) {
		return commentsService.getAllComments(postId);
	}

}





