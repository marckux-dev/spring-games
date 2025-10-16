package com.marckux.games.repositories;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.marckux.games.models.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
public class PlayerRepositoryTest {

  @Autowired
  private PlayerRepository playerRepository;
  @Autowired
  private GameRepository gameRepository;

  @Nested
  class BasicPersistence {

    @Test
    void shouldSaveAndFindPlayer() {
      Player player = Player.builder()
          .name("Alice")
          .email("alice@email.com")
          .age(28)
          .build();
      PlayerRepository repository = PlayerRepositoryTest.this.playerRepository;
      repository.save(player);
      List<Player> players = repository.findAll();
      assertThat(players)
          .hasSize(1)
          .first()
          .satisfies(saved -> {
            assertThat(saved.getId()).isNotNull();
            assertThat(saved.getName()).isEqualTo("Alice");
            assertThat(saved.getEmail()).isEqualTo("alice@email.com");
            assertThat(saved.getAge()).isEqualTo(28);
          });
    }

  }

  @Nested
  class Relationships {

    @Test
    void shouldPersistGamesForPlayer() {
      PlayerRepository plRepository = PlayerRepositoryTest.this.playerRepository;
      GameRepository gmRepository = PlayerRepositoryTest.this.gameRepository;
      Player player = Player.builder()
        .name("Alice")
        .email("alice@mail.com")
        .age(28)
        .build();
      Game game = gmRepository.save(Game.builder()
        .title("Metroid")
        .platform("GameCube")
        .pegi(16)
        .build()
      );
      player.addGame(game);
      Player saved = plRepository.save(player);
      Player reloaded = plRepository.findById(saved.getId()).orElseThrow();
      assertThat(reloaded.getGames())
        .singleElement()
        .satisfies(g ->{
          assertThat(g.getId()).isEqualTo(game.getId());
          assertThat(g.getTitle()).isEqualTo(game.getTitle());
          assertThat(g.getPlatform()).isEqualTo(game.getPlatform());
        });
    }
  }

}
