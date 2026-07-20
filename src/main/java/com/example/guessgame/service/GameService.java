package com.example.guessgame.service;

import com.example.guessgame.model.Game;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GameService {

    private final Map<String, Game> activeGames = new ConcurrentHashMap<>();

    public Game createNewGame(String sessionId) {
        Game game = new Game();
        activeGames.put(sessionId, game);
        return game;
    }

    public Game getGame(String sessionId) {
        return activeGames.computeIfAbsent(sessionId, id -> new Game());
    }

    public Map<String, Object> makeGuess(String sessionId, int guess) {
        Game game = getGame(sessionId);
        Map<String, Object> result = new HashMap<>();

        if (game.isGameOver()) {
            result.put("gameOver", true);
            result.put("won", game.isWon());
            result.put("score", game.getScore());
            result.put("attemptsLeft", game.getAttemptsLeft());
            result.put("message", "Game is already over. Please start a new game.");
            return result;
        }

        if (guess == game.getTargetNumber()) {
            game.setWon(true);
            game.setGameOver(true);
            result.put("correct", true);
            result.put("message", "🎉 Congratulations! You guessed it right!");
        } else {
            game.setScore(game.getScore() - 1);
            game.setAttemptsLeft(game.getAttemptsLeft() - 1);
            String hint = guess < game.getTargetNumber() ? "higher" : "lower";
            result.put("correct", false);
            result.put("hint", hint);

            if (game.getAttemptsLeft() <= 0) {
                game.setGameOver(true);
                result.put("message", "😔 Game Over! The number was " + game.getTargetNumber() + ".");
            } else {
                result.put("message", "❌ Wrong guess! Try a " + hint + " number.");
            }
        }

        result.put("score", game.getScore());
        result.put("attemptsLeft", game.getAttemptsLeft());
        result.put("gameOver", game.isGameOver());
        result.put("won", game.isWon());
        return result;
    }
}
