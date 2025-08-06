package com.instagram.instagram.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.instagram.instagram.Entities.Like;
import com.instagram.instagram.Repositories.LikeRepository;
@Service
public class LikeService {
	
	@Autowired
	private LikeRepository likeRepository;
	
	public void generateLike(Like like) {
     likeRepository.save(like);
	}

}
