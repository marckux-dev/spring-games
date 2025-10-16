

package com.marckux.games.models;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.ToString;
import jakarta.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table( name = "players" )
@Builder
@ToString
public class Player {

  @Id
  @GeneratedValue( strategy=GenerationType.IDENTITY )
  private Long id;

  private String name;

  private String email;

  private Integer age;

  @ManyToMany
  @JoinTable(
    name = "player_game",
    joinColumns = @JoinColumn( name = "player_id" ),
    inverseJoinColumns = @JoinColumn( name = "game_id" )
  )
  @Builder.Default
  private List<Game> games = new ArrayList<Game>();

  public Player(Long id, String name, String email, Integer age) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.age = age;
    this.games = new ArrayList<Game>();
  }

  public void addGame (Game game) {
    this.games.add(game); 
  }


}
