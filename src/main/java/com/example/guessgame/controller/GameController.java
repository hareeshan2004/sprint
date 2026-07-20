package com.example.guessgame.controller;

import com.example.guessgame.model.Game;
import com.example.guessgame.service.GameService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/")
    public String index(HttpServletRequest request, Model model) {
        String sessionId = request.getSession().getId();
        Game game = gameService.createNewGame(sessionId);
        model.addAttribute("score", game.getScore());
        model.addAttribute("attemptsLeft", game.getAttemptsLeft());
        return "index";
    }

    @PostMapping("/api/game/new")
    @ResponseBody
    public Map<String, Object> newGame(HttpServletRequest request) {
        String sessionId = request.getSession().getId();
        Game game = gameService.createNewGame(sessionId);

        Map<String, Object> response = new HashMap<>();
        response.put("score", game.getScore());
        response.put("attemptsLeft", game.getAttemptsLeft());
        response.put("gameOver", game.isGameOver());
        response.put("message", "🎲 New game started! Guess a number between 0 and 10.");
        return response;
    }

    @PostMapping("/api/game/guess")
    @ResponseBody
    public Map<String, Object> guess(@RequestParam int number, HttpServletRequest request) {
        String sessionId = request.getSession().getId();
        return gameService.makeGuess(sessionId, number);
    }
}
