package br.com.fiap.stopifyz.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
public class Quiz {
    private UUID id = UUID.randomUUID();
    private List<Question> questions = new ArrayList<>();
    private List<Player> players = new ArrayList<>();

    public void addPlayer(Player player) {
        players.add(player);
    }
}
