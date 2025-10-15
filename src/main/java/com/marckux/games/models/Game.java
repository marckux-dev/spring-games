
package com.marckux.games.models;

import java.util.HashSet;
import java.util.Set;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table( name = "games" )
public class Game {

  @Id
  @GeneratedValue( strategy=GenerationType.IDENTITY )
  private Long id;

  private String title;

  private String platform;

  private Integer pegi;

  @ManyToMany ( mappedBy = "games")
  private Set<Player> players = new HashSet<Player>();

  public Game(Long id, String title, String platform, Integer pegi) {
    this.id = id;
    this.title = title;
    this.platform = platform;
    this.pegi = pegi;
  }

}
