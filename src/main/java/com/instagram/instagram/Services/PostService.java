package com.instagram.instagram.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.instagram.instagram.Entities.Post;
import com.instagram.instagram.Repositories.PostRepository;

@Service
public class PostService {
	 
    @Autowired
	private PostRepository postRepository;
    
    public void createPost(Post post) {
    	postRepository.save(post);
    }
	 
}
