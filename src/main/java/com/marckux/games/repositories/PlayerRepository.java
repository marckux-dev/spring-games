package com.marckux.games.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.marckux.games.models.Player;

public interface PlayerRepository extends JpaRepository<Player, Long> {
  
}
 
