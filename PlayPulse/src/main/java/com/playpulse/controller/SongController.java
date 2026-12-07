package com.playpulse.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import com.playpulse.model.Song;
import com.playpulse.model.User;
import com.playpulse.repository.UserRepository;
import com.playpulse.service.SongService;


import jakarta.servlet.http.HttpSession;

@Controller 
public class SongController {

	private final SongService songService; 
	private final UserRepository userRepository;
	
	
	public SongController(SongService songService, UserRepository userRepository) {
		this.songService = songService;
		this.userRepository = userRepository; 
	}
	
	// displays Add Song page to the user 
	@GetMapping("/songs/add")
	
	public String showAddSong(HttpSession session) {
		
		// checks if user is logged in
		if (session.getAttribute("userId") == null) {
			return "redirect:/login";
		}
		
		return "addSong";
	}
	
	// processing the Add Song form
	@PostMapping("/songs/add") // runs when the Add Song form is submitted
	
	public String addSong(@RequestParam String title, @RequestParam String artist, @RequestParam String genre, HttpSession session) {
		
		Long userId = (Long) session.getAttribute("userId");
		
		if (userId == null) {
			return "redirect:/login";
		}
		
		User user = userRepository.findById(userId).orElse(null); 
		
		if (user == null) {
			return "redirect:/login";
		}
		
		songService.addSong(title, artist, genre, user);
		return "redirect:/dashboard";
	}
	
	@GetMapping("/songs")
	public String viewMoreSongs(HttpSession session, Model model) {
		
		// gets userId and checks if uses is logged in
		Long userId = (Long) session.getAttribute("userId");

		if (userId == null) {
			return "redirect:/login";
		}
		
		// retrieves the user's songs
		List<Song> songs = songService.getUserSongs(userId);
		
		// sends songs to songs.html
		model.addAttribute("songs", songs);
		
		return "songs";
	}
	
	// displays Edit Song page to the user 
	@GetMapping("/songs/edit")
	public String showEditSong(HttpSession session, Model model) {
			
		// gets userId and checks if uses is logged in
		Long userId = (Long) session.getAttribute("userId");

		if (userId == null) {
			return "redirect:/login";
		}
		
		List<Song> songs = songService.getUserSongs(userId);
		
		// shows songs in the Edit song HTML page
		model.addAttribute("songs", songs); 
			
		return "editSong";
	}
	
	// displays Delete Song page to the user 
	@GetMapping("/songs/delete")
	public String showDeleteSong(HttpSession session, Model model) {
				
		// gets userId and checks if uses is logged in
		Long userId = (Long) session.getAttribute("userId");

		if (userId == null) {
			return "redirect:/login";
		}
			
		List<Song> songs = songService.getUserSongs(userId);
			
		// shows songs in the Delete song HTML page
		model.addAttribute("songs", songs); 
				
		return "deleteSong";
	}
	
	
	// processing the Delete Song form
	@PostMapping("/songs/delete")
		
	public String deleteSong(@RequestParam Long songId, HttpSession session) {
			
		Long userId = (Long) session.getAttribute("userId");
			
		if (userId == null) {
			return "redirect:/login";
		}
			
		User user = userRepository.findById(userId).orElse(null); 
			
		if (user == null) {
			return "redirect:/login";
		}
		
		// Deletes song
		songService.deleteSong(songId, userId);
		
		return "redirect:/dashboard";
	}
		
	
}
