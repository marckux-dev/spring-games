package com.marckux.games.services;

import java.util.Optional;

import com.marckux.games.models.Game;

public interface GameService {

  public Optional<Game> findById(Long id); 

  public Game save(Game game); 

  public void deleteById(Long id); 

  public Optional<Game> update(Long id, Game gameData); 
}
