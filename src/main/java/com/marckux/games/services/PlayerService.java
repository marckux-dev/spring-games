package com.marckux.games.services;

import java.util.List;
import java.util.Optional;

import com.marckux.games.models.Player;

public interface PlayerService {

  public List findAll();

  public Optional<Player> findById(Long id);

  public Player save(Player player);

  public void deleteById(Long id);

  public Optional<Player> update(Long id, Player playerData);
}
