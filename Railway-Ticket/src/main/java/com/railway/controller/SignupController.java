package com.railway.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.railway.entity.User;
import com.railway.repository.UserRepo;

@Controller
public class SignupController {
	
	@Autowired
	private User u;
	
	@Autowired
	private UserRepo ur;
	
	
	@PostMapping("/createUser")
	public ModelAndView createUser(@RequestParam("name") String name, @RequestParam("email") String email,@RequestParam("password") String password) {
		ModelAndView mv=null;

		
		List<User> list = ur.findByEmail(email);
		
		if(list.size()==0) {
			u.setName(name);
			u.setEmail(email);
			u.setPassword(password);
			
			ur.save(u);
			mv = new ModelAndView("login");
		}
		else {
			mv = new ModelAndView("user-exist");
		}

		
		
		return mv;
				
	}
	
	
	@GetMapping("/login")
	public ModelAndView login() {
		ModelAndView mv = new ModelAndView("login");
		return mv;
	}

	
	
	

}
