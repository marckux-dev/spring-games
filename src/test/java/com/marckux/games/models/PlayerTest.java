package com.marckux.games.models;

import org.junit.jupiter.api.Test;
import java.util.HashSet;
import static org.assertj.core.api.Assertions.assertThat;

class PlayerTest {

    @Test
    void constructorShouldAssignFields() {
        Player p = new Player(1L, "Laura", "laura@example.com", 28);

        assertThat(p.getId()).isEqualTo(1L);
        assertThat(p.getName()).isEqualTo("Laura");
        assertThat(p.getEmail()).isEqualTo("laura@example.com");
        assertThat(p.getAge()).isEqualTo(28);
    }

    @Test
    void shouldAllowUpdatingFields() {
        Player p = new Player();
        p.setName("John");
        p.setEmail("john@example.com");
        p.setAge(25);

        assertThat(p.getName()).isEqualTo("John");
        assertThat(p.getEmail()).isEqualTo("john@example.com");
        assertThat(p.getAge()).isEqualTo(25);
    }

    @Test
    void shouldHandleGamesRelationship() {
        Game g = new Game(1L, "Zelda", "Switch", 12);
        Player p = new Player();
        p.setGames(new HashSet<>());
        p.getGames().add(g);

        assertThat(p.getGames()).hasSize(1);
        assertThat(p.getGames().iterator().next().getTitle()).isEqualTo("Zelda");
    }
}

