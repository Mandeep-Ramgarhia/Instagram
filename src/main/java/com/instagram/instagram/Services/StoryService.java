package com.instagram.instagram.Services;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;
import java.util.UUID;
   
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.instagram.instagram.Entities.Story;
import com.instagram.instagram.Repositories.StoryRepository;


@Service
public class StoryService {
	
	@Autowired
	private StoryRepository storyRepository; 
	
	public void createStory(String userId, String postId, MultipartFile contentType, String text) throws IOException {
		System.out.println(userId);
		System.out.println(postId);
		System.out.println(contentType.getOriginalFilename());
		System.out.println(text);
		System.out.println("stories");
		
		//logic for creating folder
		 File folder=new File("Stories");
		 
		 if(folder.exists()) {
			 System.out.println("Folder already exists");
		 }else {
			 folder.mkdir();
			 System.out.println("Your folder named as 'Stories' has been created successfully..");
		 }

		 
		 //file uploading and saving in folder
		InputStream mt= contentType.getInputStream();
		
		Path storyPath=Paths.get("Stories", contentType.getOriginalFilename());
		 Files.copy(mt, storyPath, StandardCopyOption.REPLACE_EXISTING);
		 //saving data into database
		  
		 Story story=new Story();  
		 story.setUserId(userId);
		 story.setPostId(postId);
		 story.setContentType(contentType.getContentType());
		 story.setStoryPath(storyPath.toString());
		 story.setText(text);
		 storyRepository.save(story);
	}
	
	public void deleteStory(UUID deleteId) {
		
//		checking story exists or not  
		
		 Optional <Story> stories=storyRepository.findById(deleteId);
		 if(stories.isEmpty()) {
			 System.out.println("Not found");
		 }else {
			Story story= stories.get();
			File file=new File(story.getStoryPath());
			file.delete();
			System.out.println("Your story has been deleted..");
		 }
		 System.out.println(storyRepository.findById(deleteId));
		 storyRepository.deleteById(deleteId); 
		
	}
}
