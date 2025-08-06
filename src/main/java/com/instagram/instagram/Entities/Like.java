package com.instagram.instagram.Entities;

import java.util.UUID;

//import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Post_Like")
public class Like {
	@Id
	@GeneratedValue
	private UUID id;
	private String userId;
	private String postId;
	private String createdAt;
}
