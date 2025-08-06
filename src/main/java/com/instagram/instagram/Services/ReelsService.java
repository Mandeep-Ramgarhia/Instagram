package com.instagram.instagram.Services;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.instagram.instagram.Entities.Reels;
import com.instagram.instagram.Repositories.ReelsRepository;

@Service
public class ReelsService {

	@Autowired
	private ReelsRepository reelsRepository;

	public void createReel(String userId, String description, String title, MultipartFile reel) throws IOException {
		System.out.println(userId);
		System.out.println(description);
		System.out.println(title);
		System.out.println(reel.getOriginalFilename());
		System.out.println("Reel Post");
		// creating  folder 
		File folder=new File("Reels");
		
		if(folder.exists()) {
			System.out.println("Folder Already Exist");
		}else {
			folder.mkdir();
			System.out.println("Your folder has been Created Sucessfully");
		}
		
		//creating a reel object for data store in database
		Path path=Paths.get("Reels",reel.getOriginalFilename());
		
		// saving reel in folder
		InputStream im=reel.getInputStream();
		Files.copy(im,path,StandardCopyOption.REPLACE_EXISTING);
		Reels reels=new Reels();
		reels.setUserId(userId);
		reels.setDescription(description);
		reels.setTitle(title);
		reels.setReel(path.toString());
		reelsRepository.save(reels);
	}

	public void deleteReel(UUID reelID) {
		reelsRepository.deleteById(reelID);
	}

	public List<Reels> getAllReels() {
		return reelsRepository.findAll();

	}

}
