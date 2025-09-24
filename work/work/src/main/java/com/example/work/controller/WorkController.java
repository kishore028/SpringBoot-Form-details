package com.example.work.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.work.model.User;
import com.example.work.service.FormService;

@Controller
public class WorkController {
	@Autowired
	FormService userService;
	
	@GetMapping("/form")
	public String getall(Model model) {
		model.addAttribute("user", new User());
		return "form";
		
	}
	
	 @PostMapping("/form")
	    public String submitForm(@ModelAttribute User user) {
	        userService.saveUser(user);
	        return "redirect:/users";
	    }

	    @GetMapping("/users")
	    public String viewUsers(Model model) {
	        model.addAttribute("users", userService.getAllUsers());
	        return "users";
	    }}
