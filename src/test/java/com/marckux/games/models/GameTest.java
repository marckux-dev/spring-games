package com.marckux.games.models;

import org.junit.jupiter.api.Test;
import java.util.HashSet;
import static org.assertj.core.api.Assertions.assertThat;

class GameTest {

    @Test
    void constructorShouldAssignFields() {
        Game game = new Game(1L, "Zelda", "Switch", 12);

        assertThat(game.getId()).isEqualTo(1L);
        assertThat(game.getTitle()).isEqualTo("Zelda");
        assertThat(game.getPlatform()).isEqualTo("Switch");
        assertThat(game.getPegi()).isEqualTo(12);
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
        game.setPlayers(new HashSet<>());
        game.getPlayers().add(player);

        assertThat(game.getPlayers()).hasSize(1);
        assertThat(game.getPlayers().iterator().next().getName()).isEqualTo("Marcos");
    }
}

