package com.marckux.games.repositories;

import com.marckux.games.models.Game;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class GameRepositoryTest {

    @Autowired
    private GameRepository gameRepository;

    @Test
    void shouldSaveAndFindGame() {
        Game game = new Game(null, "Zelda", "Switch", 12);
        gameRepository.save(game);

        List<Game> all = gameRepository.findAll();

        assertThat(all).hasSize(1);
        assertThat(all.get(0).getTitle()).isEqualTo("Zelda");
        assertThat(all.get(0).getPlatform()).isEqualTo("Switch");
    }

    @Test
    void shouldFindById() {
        Game saved = gameRepository.save(new Game(null, "Halo", "Xbox", 16));
        var found = gameRepository.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Halo");
    }
}

