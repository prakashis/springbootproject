package com.railway.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.railway.entity.User;

public interface UserRepo extends JpaRepository<User,String> {
	
	 List<User> findByEmailAndPassword(String email,String password);
	 
	 List<User> findByEmail(String email);
	 


}
 