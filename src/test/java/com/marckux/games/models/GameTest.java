package com.marckux.games.models;

import org.junit.jupiter.api.Test;
import java.util.HashSet;
import static org.assertj.core.api.Assertions.assertThat;

class GameTest {

  @Test
  void constructorShouldAssignFields() {
    Game game = new Game(1L, "Zelda", "Switch", 12);
    // TO DELETE
    System.out.println(game);
    //
    assertThat(game.getId()).isEqualTo(1L);
    assertThat(game.getTitle()).isEqualTo("Zelda");
    assertThat(game.getPlatform()).isEqualTo("Switch");
    assertThat(game.getPegi()).isEqualTo(12);
  }

  @Test
  void builderShouldAssingFields() {
    Game game = Game.builder()
      .title("Zelda")
      .platform("Switch")
      .pegi(12)
      .build();
    assertThat(game.getTitle()).isEqualTo("Zelda");
    assertThat(game.getPlatform()).isEqualTo("Switch");
    assertThat(game.getPegi()).isEqualTo(12);
  }

  @Test
  void toStringWorks() {
    Game game = new Game(1L, "Zelda", "Switch", 12);
    assertThat(game.toString())
      .isEqualTo("Game(id=1, title=Zelda, platform=Switch, pegi=12, players=[])");
  }

  @Test
  void shouldAllowUpdatingFields() {
    Game game = new Game();
    game.setTitle("Halo");
    game.setPlatform("Xbox");
    game.setPegi(16);

    assertThat(game.getTitle()).isEqualTo("Halo");
    assertThat(game.getPlatform()).isEqualTo("Xbox");
    assertThat(game.getPegi()).isEqualTo(16);
  }

  @Test
  void shouldHandlePlayersRelationship() {
    Player player = new Player(1L, "Marcos", "marcos@example.com", 30);
    Game game = new Game();
    game.getPlayers().add(player);

    assertThat(game.getPlayers()).hasSize(1);
    assertThat(game.getPlayers().iterator().next().getName()).isEqualTo("Marcos");
  }
}
