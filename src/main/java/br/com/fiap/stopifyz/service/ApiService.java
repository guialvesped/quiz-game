package br.com.fiap.stopifyz.service;

import br.com.fiap.stopifyz.model.Player;
import br.com.fiap.stopifyz.model.Room;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ApiService {

    private List<Room> rooms = new ArrayList<>();

    public Room createRoom(String playerName) {
        var player = new Player(playerName);
        var room = new Room(player);
        rooms.add(room);
        return room;
    }
}
