package com.instagram.instagram.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor 
@NoArgsConstructor
@Entity
public class User {
	@Id
	private String email;
	private String contactNumber;
	private String username;
	private String password;
	private String fullName;
}
