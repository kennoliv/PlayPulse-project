package com.playpulse.repository;

import com.playpulse.model.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


// creates repository for User objects (with Long ID's)
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String username);
	
	boolean existsByUsername(String username);
}
