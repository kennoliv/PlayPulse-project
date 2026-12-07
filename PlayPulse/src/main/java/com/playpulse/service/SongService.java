package com.playpulse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.playpulse.model.Song;
import com.playpulse.model.User;
import com.playpulse.repository.SongRepository;

@Service // Spring annotation
public class SongService {

	private final SongRepository songRepository;
	
	public SongService(SongRepository songRepository) {
		this.songRepository = songRepository;
	}
	
	public Song addSong(String title, String artist, String genre, User user) {
		Song song = new Song(title, artist, genre);
		
		song.setUser(user);
		
		return songRepository.save(song);
	}
	
	public List<Song> getUserSongs(Long userId) {
		return songRepository.findByUser_Id(userId);
	}
	
	// for editing or updating an existing song
	public boolean editSong(Long songId, Long userId, String newTitle, String newArtist, String newGenre) {
		
		// searches for the song ID
		Song song = songRepository.findById(songId).orElse(null);
		
		// checks what user owns the song, and if the song exists
		if (song != null && song.getUser() != null && song.getUser().getId().equals(userId)) {
			
			// updates or edits the song info
			song.setTitle(newTitle);
			song.setArtist(newArtist);
			song.setGenre(newGenre);
			
			// saves the edited song to the SQL database
			songRepository.save(song);
			
			return true; 
		}
		
		// if the song does not belong to the specific user, or if it was not found
		return false;
	}
	
	
	// for deleting an existing song
	public boolean deleteSong(Long songId, Long userId) {
		
		// searches for the song
		Song song = songRepository.findById(songId).orElse(null);
		
		// checks what user owns the song and if the song exists
		if (song != null && song.getUser() != null && song.getUser().getId().equals(userId)) {
		
			// deletes the song from the SQL database
			songRepository.deleteById(songId);
			
			return true;
	}
		// if the song does not belong to the specific user, or if it was not found
		return false; 
	
	}
}