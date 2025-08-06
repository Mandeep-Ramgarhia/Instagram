package com.instagram.instagram.Entities;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comments {
	@Id
	@GeneratedValue
	private UUID id;
	private String userId;
	private String postId;
	private String text;
	private String createdAt;  
}
