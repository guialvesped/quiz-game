package br.com.fiap.stopifyz.model;

import lombok.Data;

import java.util.UUID;

@Data
public class Player {

    private UUID id = UUID.randomUUID();
    private String name;
    private int Score;
    private Boolean active;

    public Player(String name) {
        this.name = name;
        this.active = true;
    }
}
