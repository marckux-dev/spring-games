import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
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
  public List<Player> getAll() {
    return playerService.findAll();
  }

}
