
package com.railway.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.railway.entity.User;
import com.railway.repository.UserRepo;

@Controller
public class LoginController {
	
	@Autowired 
	private UserRepo ur;
	
	@Autowired
	private User u;
	
	@PostMapping("/validateUser")
	public ModelAndView login(@RequestParam("email") String email, @RequestParam("password") String password) {
		
		ModelAndView mv = null;
		List<User> list = ur.findByEmailAndPassword(email, password);
		
		if(list.size()==0) {
			mv = new ModelAndView("error");
		}
		else {
			mv = new ModelAndView("home");
			mv.addObject("name", list.get(0).getName());
			mv.addObject("email", list.get(0).getEmail());
		}
		
		
		return mv;
	}
}
