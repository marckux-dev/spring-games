
package com.marckux.games.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marckux.games.models.Player;
import com.marckux.games.repositories.PlayerRepository;


@Service
@Transactional
public class PlayerServiceImpl implements PlayerService {

  private final PlayerRepository playerRepository;

  public PlayerServiceImpl(PlayerRepository playerRepository) {
    this.playerRepository = playerRepository;
  }

  public List findAll() {
    return this.playerRepository.findAll();
  }

  public Optional<Player> findById(Long id) {
    return this.playerRepository.findById(id);
  }

  public Player save(Player player) {
    return this.playerRepository.save(player);
  }

  public void deleteById(Long id) {
    this.playerRepository.deleteById(id);
  }

  public Optional<Player> update(Long id, Player playerData) {
    return this.findById(id)
      .map(player -> {
        if (playerData.getName() != null) player.setName(playerData.getName());
        if (playerData.getEmail() != null) player.setEmail(playerData.getEmail());
        if (playerData.getAge() != null) player.setAge(playerData.getAge());
        return this.save(player);
      });
  }
  
}
