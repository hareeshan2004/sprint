package com.example.guessgame.model;

import java.util.concurrent.ThreadLocalRandom;

public class Game {

    private static final int MIN_NUMBER = 0;
    private static final int MAX_NUMBER = 10;
    private static final int STARTING_ATTEMPTS = 10;
    private static final int STARTING_SCORE = 10;

    private final int targetNumber;
    private int attemptsLeft;
    private int score;
    private boolean gameOver;
    private boolean won;

    public Game() {
        this.targetNumber = ThreadLocalRandom.current().nextInt(MIN_NUMBER, MAX_NUMBER + 1);
        this.attemptsLeft = STARTING_ATTEMPTS;
        this.score = STARTING_SCORE;
        this.gameOver = false;
        this.won = false;
    }

    public int getTargetNumber() {
        return targetNumber;
    }

    public int getAttemptsLeft() {
        return attemptsLeft;
    }

    public void setAttemptsLeft(int attemptsLeft) {
        this.attemptsLeft = attemptsLeft;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public boolean isWon() {
        return won;
    }

    public void setWon(boolean won) {
        this.won = won;
    }
}
