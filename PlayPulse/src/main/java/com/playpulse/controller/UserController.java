package com.playpulse.controller;

import java.util.Optional;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

import com.playpulse.model.User;
import com.playpulse.service.UserService;


@Controller

public class UserController {
	private final UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	
	// displaying registration page
	@GetMapping("/register")
	
	public String displayRegistrationPage(Model model, HttpSession session) { 
		model.addAttribute("user", new User()); // connects the HTML form to the user object
		
		return "register";
    }
	
	
	// processing user registration form
	@PostMapping("/register")
	
	public String registerUser(@ModelAttribute("user") User user, @RequestParam("confirmPassword") String confirmPassword, Model model) { // data binding

		
		// checks for mismatching passwords
		if (!user.getPassword().equals(confirmPassword)) {
			model.addAttribute("error", "Passwords do not match.");
			
			return "register";
		}
		
		
		// username validation
		if (userService.usernameExists(user.getUsername())) {
			model.addAttribute("error", "Username is already taken.");
			
			return "register";
		}
		
		userService.registerUser(user); // saves account if validated 
		
		return "redirect:/login";
	}
	
	
	// displaying login page
	@GetMapping("/login")
		
		public String displayLoginPage() {
			return "login";
		}
		
	// processing user login form
	@PostMapping("/login")
	
		public String loginUser(@RequestParam("username") String username, @RequestParam("password") String password, Model model, HttpSession session) {
			
			Optional<User> optionalUser = userService.findByUsername(username); // retrieves user information
			
			if (optionalUser.isEmpty()) {
				model.addAttribute ("error", "Invaild username or password.");
				
				return "login";
			}
			
		User user = optionalUser.get();
		
		if (!user.getPassword().equals(password)) {
			model.addAttribute("error", "Invalid username or password.");
			
			return "login";
		}
		
		// storing current logged in user's information
		session.setAttribute("userId", user.getId());
		session.setAttribute("name", user.getName());
		
			return "redirect:/dashboard";
	}
}
