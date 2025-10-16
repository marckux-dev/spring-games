package com.marckux.games.services;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.extension.ExtendWith;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.verify;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.marckux.games.models.Game;
import com.marckux.games.repositories.GameRepository;

@ExtendWith(MockitoExtension.class)
public class GameServiceImplTest {

  @Mock
  private GameRepository gameRepository;
  
  @InjectMocks
  private GameServiceImpl gameService;

  private List<Game> games;

  @BeforeEach
  void setUp() {
    this.games = List.of(
      new Game(1L, "Super Mario", "Switch", 3),
      new Game(2L, "Zelda", "Nintendo", 12)
    );
  }

  @Test
  void findAllShouldDelegateToRepository() {
    when(this.gameRepository.findAll()).thenReturn(this.games);
    assertThat(this.gameService.findAll()).isEqualTo(this.games);
    verify(this.gameRepository).findAll();
  }

  void findByIdShouldReturnRepositoryResult() {
    Game game = this.games.get(1);
    when(this.gameRepository.findById(2L)).thenReturn(Optional.of(game));
    Optional<Game> found = this.gameService.findById(2L);
    assertThat(found).contains(game);
    verify(gameRepository).findById(2L);
  }

  @Test
  void findByIdShouldReturnEmptyOptionalGameWhenGameNotFound() {
    when(this.gameRepository.findById(5L)).thenReturn(Optional.empty());
    Optional<Game> found = this.gameService.findById(5L);
    assertThat(found).isEmpty();
  }

  @Test
  void saveShouldCallRepositorySaveMethod() {
    Game gameData = new Game(null, "Minecraft", "PC", 16);
    Game savedGame = new Game(3L, "Minecraft", "PC", 16);
    when(this.gameRepository.save(gameData)).thenReturn(savedGame);
    Game result = this.gameService.save(gameData);
    assertThat(result).isEqualTo(savedGame);
    verify(this.gameRepository).save(gameData);
  }

  @Test
  void deleteShouldCallRepositoryDeleteMethod() {
    this.gameService.deleteById(1L);
    verify(this.gameRepository).deleteById(1L);
  }

  @Test
  void updateShouldModifyOnlyProvidedFields() {
    Game game = this.games.get(0);
    Game gameData = Game.builder() 
      .title("Pokemon")
      .pegi(12)
      .build();
    when(this.gameRepository.findById(1L)).thenReturn(Optional.of(game));
    when(this.gameRepository.save(game)).thenReturn(game);
    Optional<Game> updated = this.gameService.update(1L, gameData);
    assertThat(updated).isPresent();
    assertThat(updated.get().getId()).isEqualTo(1L);
    assertThat(updated.get().getTitle()).isEqualTo("Pokemon");
    assertThat(updated.get().getPlatform()).isEqualTo("Switch");
    assertThat(updated.get().getPegi()).isEqualTo(12);
    verify(this.gameRepository).save(game);
  }
  
  @Test
  void updateShouldReturnEmptyWhenGameNotFound() {
    Game gameData = Game.builder() 
      .title("Pokemon")
      .pegi(12)
      .build();
    when(this.gameRepository.findById(6L)).thenReturn(Optional.empty());
    Optional<Game> updated = this.gameService.update(6L, gameData);
    assertThat(updated).isEmpty();
    verify(gameRepository, never()).save(any());
  }
  
}
