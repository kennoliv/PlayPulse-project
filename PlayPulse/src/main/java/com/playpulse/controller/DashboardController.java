package com.playpulse.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.GetMapping;

import com.playpulse.model.Song;
import com.playpulse.service.SongService;

import jakarta.servlet.http.HttpSession; 

@Controller

public class DashboardController {
	
	private final SongService songService; 
	
	public DashboardController(SongService songService) {
		this.songService = songService;
	}
	
	
	@GetMapping("/dashboard")
	
	public String showDashboard(Model model, HttpSession session) {
		
		
		// checks if user is logged in
		if (session.getAttribute("userId") == null) {
			return "redirect:/login";
		}
		
		// retrieving user ID from the session
		Long userId = (Long) session.getAttribute("userId");
				
		// retrieving user name from the session
		String name = (String) session.getAttribute("name");
		
		// retrieving user's songs from the database
		List<Song> songs = songService.getUserSongs(userId);
		
		model.addAttribute("name", name); // sends user name to the HTML Dashboard page
		model.addAttribute("songs", songs); // sends songs to the Dashboard page 
		
		return "dashboard";
		
	}
	
}
