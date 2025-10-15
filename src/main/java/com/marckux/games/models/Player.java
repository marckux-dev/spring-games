

package com.marckux.games.models;

import java.util.HashSet;
import java.util.Set;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table( name = "players" )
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
  private Set<Game> games = new HashSet<Game>();

  public Player(Long id, String name, String email, Integer age) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.age = age;
  }

  public void addGame (Game game) {
    this.games.add(game); 
  }


}
