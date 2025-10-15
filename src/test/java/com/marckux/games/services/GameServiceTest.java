// path: src/test/java/com/marckux/games/services/GameServiceTest.java
package com.marckux.games.services;

import com.marckux.games.models.Game;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class GameServiceTest {

    @Autowired
    private GameService gameService;

    @Test
    void shouldSaveAndRetrieveGame() {
        Game g = new Game(null, "Mario Kart", "Switch", 3);
        Game saved = gameService.save(g);

        assertThat(saved.getId()).isNotNull();

        var found = gameService.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Mario Kart");
    }

    @Test
    void shouldUpdateExistingGame() {
        Game saved = gameService.save(new Game(null, "FIFA 22", "PS5", 3));
        Game update = new Game();
        update.setPlatform("PS4");

        var updated = gameService.update(saved.getId(), update);

        assertThat(updated).isPresent();
        assertThat(updated.get().getPlatform()).isEqualTo("PS4");
        assertThat(updated.get().getTitle()).isEqualTo("FIFA 22");
    }

    @Test
    void shouldDeleteGame() {
        Game saved = gameService.save(new Game(null, "Cyberpunk", "PC", 18));
        gameService.deleteById(saved.getId());
        assertThat(gameService.findById(saved.getId())).isEmpty();
    }
}

