package com.instagram.instagram.Services;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.instagram.instagram.Entities.Comments;
import com.instagram.instagram.Repositories.CommentsRepository;
@Service
public class CommentsService {
	
	@Autowired
	private CommentsRepository commentsRepository;
	
	public void generateComment(Comments comments) {
		@SuppressWarnings("deprecation")
		String date=new Date().toLocaleString();
		comments.setCreatedAt(date);
		commentsRepository.save(comments);
	}
	
	public void deleteComment(UUID commentsId) {
		commentsRepository.deleteById(commentsId);
	}
	
	public List<Comments> getAllComments(String postId) {
		return commentsRepository.findByPostId(postId);
	}

}
