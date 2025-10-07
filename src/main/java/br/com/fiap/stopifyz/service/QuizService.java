package br.com.fiap.stopifyz.service;

import br.com.fiap.stopifyz.controller.QuizController;
import br.com.fiap.stopifyz.model.Player;
import br.com.fiap.stopifyz.model.Quiz;
import br.com.fiap.stopifyz.repository.QuizRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class QuizService {

    private final QuizRepository quizRepository;
    private Map<UUID, List<SseEmitter>> emitters = new ConcurrentHashMap<>();

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public QuizController.StartResponse startQuiz(String playerName) {
        var player = new Player(playerName);
        var quiz = quizRepository.getQuiz();
        quiz.addPlayer(player);
        sendEventToQuiz("player.joined", player);
        return new QuizController.StartResponse(player.getId());
    }

    public SseEmitter streamQuiz(){
        var emitter = new SseEmitter(0L);
        emitters.computeIfAbsent(quizRepository.getQuiz().getId(), k -> new CopyOnWriteArrayList<>()).add(emitter);
        return emitter;
    }

    public void exitQuiz(UUID playerId) {
        Quiz quiz = quizRepository.getQuiz();
        Player player = quiz.getPlayers().stream().filter(
                p -> p.getId().equals(playerId)
        ).findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Player not found"));
        player.setActive(false);
        sendEventToQuiz("player.exited", player);
    }

    private void sendEventToQuiz(String eventName, Object data) {
        var quizEmitters = emitters.get(quizRepository.getQuiz().getId());
        if (quizEmitters == null) return;

        List<SseEmitter> deadEmitters = new ArrayList<>();
        for (var emitter : quizEmitters) {
            try {
                emitter.send(SseEmitter.event()
                        .name(eventName)
                        .data(data));
            } catch (Exception e) {
                deadEmitters.add(emitter);
            }
        }
        quizEmitters.removeAll(deadEmitters);
    }
}
