package com.railway.entity;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Component
@Getter
@Setter
@Scope("prototype")
public class User {
	
	@Id
	private String email;

	
	@Column(length = 30)
	private String name;
	
	
	
	private String password; 
}



