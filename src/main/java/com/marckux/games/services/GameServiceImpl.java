package com.marckux.games.services;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import com.marckux.games.models.Game;
import com.marckux.games.repositories.GameRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class GameServiceImpl implements GameService {
  private final GameRepository gameRepository;

  public GameServiceImpl( GameRepository gameRepository ) {
    this.gameRepository = gameRepository; 
  }

  public List<Game> findAll() {
    return this.gameRepository.findAll();
  }

  public Optional<Game> findById(Long id) {
    return this.gameRepository.findById(id);
  }

  public Game save(Game game) {
    return this.gameRepository.save(game);
  }

  public void deleteById(Long id) {
    this.gameRepository.deleteById(id);
  }

  public Optional<Game> update(Long id, Game gameData) {
    return this.findById(id)
      .map(game -> {
        if (gameData.getTitle() != null) game.setTitle(gameData.getTitle());
        if (gameData.getPlatform() != null) game.setPlatform(gameData.getPlatform());
        if (gameData.getPegi() != null) game.setPegi(gameData.getPegi());
        return this.save(game);
      });
  }
  
}
