package br.com.fiap.stopifyz.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
public class Quiz {
    private UUID id = UUID.randomUUID();
    private List<Question> questions;
    private List<Player> players;

    public void addPlayer(Player player) {
        players.add(player);
    }
}
