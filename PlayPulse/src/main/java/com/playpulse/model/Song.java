package com.playpulse.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "songs")
public class Song {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	 
	private String title; 
	private String artist;
	private String genre; 
	
	// One user owns the song
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user; 
	
	
	// Constructor required by JPA / Hibernate 
	protected Song() {
	}
		
	// constructor
	public Song(String title, String artist, String genre) {
		// assigns values to the private fields for a newly created Song object
		this.title = title;
		this.artist = artist;
		this.genre = genre; 
	}
	

	// getter methods 
	public Long getId() {
		return id;
	}
	
	public User getUser() {
		return user;
	}
	
	public String getTitle() {
		return title; 
	}
	
	public String getArtist() {
		return artist;
	}
	
	public String getGenre() {
		return genre; 
	}
	
	
	// setter methods 
	public void setUser(User user) {
		this.user = user;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setArtist(String artist) {
		this.artist = artist;
	}
	
	public void setGenre(String genre) {
		this.genre = genre; 
	}
 	
	
}
