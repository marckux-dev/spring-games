package com.marckux.games.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.marckux.games.models.Game;

public interface GameRepository extends JpaRepository<Game, Long> {
  
}
 
