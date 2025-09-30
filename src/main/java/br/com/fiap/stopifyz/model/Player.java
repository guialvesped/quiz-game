package br.com.fiap.stopifyz.model;

import lombok.Data;

import java.util.UUID;

@Data
public class Player {

    private UUID id = UUID.randomUUID();
    private String name;

    public Player(String playerName) {
        this.name = playerName;
    }
}
