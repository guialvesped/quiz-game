package br.com.fiap.stopifyz.controller;

import br.com.fiap.stopifyz.model.Room;
import br.com.fiap.stopifyz.service.ApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class ApiController {

    private final ApiService apiService;

    public record RoomRequest(String playerName) {}

    @PostMapping("room")
    public Room createRoom(@RequestBody RoomRequest request) {
        return apiService.createRoom(request.playerName());
    }

    @GetMapping("/room/{code}")
    public Room getRoom(@PathVariable String code) {
        return apiService.getRoomByCode(code);
    }

}
