package br.com.fiap.stopifyz.model;

import lombok.Data;

import java.util.UUID;

@Data
public class Alternative {
    private UUID id = UUID.randomUUID();
    private String text;
    private boolean correct;
}
