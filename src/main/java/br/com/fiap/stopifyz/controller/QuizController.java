package br.com.fiap.stopifyz.controller;

import br.com.fiap.stopifyz.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    public record StartRequest(String playerName){};
    public record ExitRequest(UUID playerId) {}
    public record StartResponse(UUID playerId){};

    @PostMapping("/start")
    public StartResponse start(@RequestBody StartRequest request){
        return quizService.startQuiz(request.playerName);
    }

    @GetMapping("/stream/admin")
    public SseEmitter streamAdmin() {
        return quizService.streamQuiz();
    }

    @PostMapping("/exit")
    public void exit(@RequestBody ExitRequest request) {
        quizService.exitQuiz(request.playerId);
    }
}
