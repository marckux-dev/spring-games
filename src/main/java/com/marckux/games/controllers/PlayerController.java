import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marckux.games.exceptions.ResourceNotFoundException;
import com.marckux.games.models.Player;
import com.marckux.games.services.PlayerService;

@RestController
@RequestMapping("api/players")
public class PlayerController {

  private final PlayerService playerService;

  public PlayerController(PlayerService playerService) {
    this.playerService = playerService;
  }

  @GetMapping("/")
  public ResponseEntity<List<Player>> findAll() {
    return ResponseEntity.ok(playerService.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Player> findById(@PathVariable Long id) {
    Player player = this.playerService.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("Player not found with id " + id))
    ;
    return ResponseEntity.ok(player);
  }

  @PostMapping("/")
  public ResponseEntity<Player> save(@RequestBody Player playerData) {
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(this.playerService.save(playerData))
    ;
  }

  @PatchMapping("/{id}")
  public ResponseEntity<Player> update(@PathVariable Long id, @RequestBody Player playerData) {
    Player player = this.playerService.update(id, playerData)
      .orElseThrow(() -> new ResourceNotFoundException("Player not found with id " + id))
    ;
    return ResponseEntity.ok(player);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<void> delete(@PathVariable Long id) {
    this.playerService.deleteById(id);
    return ResponseEntity.noContent().build();
  }

}
