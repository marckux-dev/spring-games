package com.marckux.games.services;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.any;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.marckux.games.models.Player;
import com.marckux.games.repositories.PlayerRepository;

import com.marckux.games.debugging.Color;
import static com.marckux.games.debugging.Debug.printCol;

@ExtendWith(MockitoExtension.class)
public class PlayerServiceImplTest {

  @Mock
  private PlayerRepository playerRepository;

  @InjectMocks
  private PlayerServiceImpl playerService;

  private List<Player> players;

  @BeforeEach
  void setUp() {
    this.players = List.of(
      new Player(1L, "Alice", "alice@mail.com", 25),
      new Player(2L, "Bob", "bob@mail.com", 30)
    );
  }

  @Test
  void shouldWorkAllways() {
    assert (true);
  }

  @Test
  void findAllShouldDelegateToRepository() {
    when(this.playerRepository.findAll()).thenReturn(this.players);
    assertThat(this.playerService.findAll()).isEqualTo(this.players);
    verify(this.playerRepository).findAll();
  }

  @Test
  void findByIdShouldReturnRepositoryResult() {
    Player player = this.players.get(1);
    when(this.playerRepository.findById(2L)).thenReturn(Optional.of(player));
    Optional<Player> found = this.playerService.findById(2L);
    assertThat(found).contains(player);
    verify(playerRepository).findById(2L);
  }

  @Test
  void findByIdShouldReturnEmptyOptionalPlayerWhenGameNotFound() {
    when(this.playerRepository.findById(5L)).thenReturn(Optional.empty());
    Optional<Player> found = this.playerService.findById(5L);
    assertThat(found).isEmpty();
  }

  @Test
  void saveShouldCallRepositorySaveMethod() {
    Player playerData = new Player(null, "Jaime", "jaime@email.com", 19);
    Player savedPlayer = new Player(3L, "Jaime", "jaime@email.com", 19);
    when(this.playerRepository.save(playerData)).thenReturn(savedPlayer);
    Player result = this.playerService.save(playerData);
    assertThat(result).isEqualTo(savedPlayer);
    verify(this.playerRepository).save(playerData);
  }

  @Test
  void deleteShouldCallRepositoryDeleteMethod() {
    this.playerService.deleteById(1L);
    verify(this.playerRepository).deleteById(1L);
  }

  @Test
  void updateShouldModifyOnlyProvidedFields() {
    Player player = this.players.get(0);
    Player playerData = Player.builder() 
      .name("Mary")
      .age(18)
      .build();
    when(this.playerRepository.findById(1L)).thenReturn(Optional.of(player));
    when(this.playerRepository.save(player)).thenReturn(player);
    Optional<Player> updated = this.playerService.update(1L, playerData);
    assertThat(updated).isPresent();
    assertThat(updated.get().getId()).isEqualTo(1L);
    assertThat(updated.get().getName()).isEqualTo("Mary");
    assertThat(updated.get().getEmail()).isEqualTo("alice@mail.com");
    assertThat(updated.get().getAge()).isEqualTo(18);
    verify(this.playerRepository).save(player);
  }
  
  @Test
  void updateShouldReturnEmptyWhenPlayerNotFound() {
    Player playerData = Player.builder() 
      .name("Mary")
      .age(18)
      .build();
    when(this.playerRepository.findById(6L)).thenReturn(Optional.empty());
    Optional<Player> updated = this.playerService.update(6L, playerData);
    assertThat(updated).isEmpty();
    verify(playerRepository, never()).save(any());
  }

}
