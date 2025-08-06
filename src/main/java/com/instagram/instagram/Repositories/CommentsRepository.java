package com.instagram.instagram.Repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.instagram.instagram.Entities.Comments;

@Repository
public interface CommentsRepository extends JpaRepository<Comments, UUID>{
	
	public List<Comments> findByPostId(String postId);

}
