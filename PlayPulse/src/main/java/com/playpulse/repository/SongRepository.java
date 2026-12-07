package com.playpulse.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.playpulse.model.Song;


public interface SongRepository extends JpaRepository<Song, Long> {

	// finds songs that belong to one user
	List<Song> findByUser_Id(Long userId);
}
