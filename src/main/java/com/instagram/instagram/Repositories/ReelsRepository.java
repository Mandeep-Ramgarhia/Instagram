package com.instagram.instagram.Repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.instagram.instagram.Entities.Reels;
@Repository
public interface ReelsRepository extends JpaRepository<Reels,UUID> {
	

}
