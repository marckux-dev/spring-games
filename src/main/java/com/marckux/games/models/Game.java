
package com.marckux.games.models;

import java.util.List;
import java.util.ArrayList;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;
import jakarta.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table( name = "games" )
@Builder
@ToString
public class Game {

  @Id
  @GeneratedValue( strategy=GenerationType.IDENTITY )
  private Long id;

  private String title;

  private String platform;

  private Integer pegi;

  @ManyToMany ( mappedBy = "games")
  @Builder.Default
  private List<Player> players = new ArrayList<Player>();

  public Game(Long id, String title, String platform, Integer pegi) {
    this.id = id;
    this.title = title;
    this.platform = platform;
    this.pegi = pegi;
    this.players = new ArrayList<Player>();
  }

}
