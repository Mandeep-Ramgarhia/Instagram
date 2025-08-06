package com.instagram.instagram.Entities;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
  
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Post {

	@Id
	@GeneratedValue
	private UUID id;
	private String userId;  //userName
	private String caption; // caption , edit in future also
	private String imgUrl; // image 
	private String location; // location from where we post the image
	private String createdId; // created time and date when it was posted
	private String updatedId; // update the caption only 
}
