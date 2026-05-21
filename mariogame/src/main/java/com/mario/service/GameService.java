package com.mario.service;

import com.mario.model.GameScore;
import com.mario.model.Player;
import com.mario.model.SavedGame;
import com.mario.repository.GameScoreRepository;
import com.mario.repository.PlayerRepository;
import com.mario.repository.SavedGameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class GameService {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private GameScoreRepository gameScoreRepository;

    @Autowired
    private SavedGameRepository savedGameRepository;

    // ======= PLAYER OPERATIONS =======

    public Player getOrCreatePlayer(String username) {
        return playerRepository.findByUsername(username)
                .orElseGet(() -> {
                    Player player = new Player(username);
                    return playerRepository.save(player);
                });
    }

    public Optional<Player> getPlayerById(Long id) {
        return playerRepository.findById(id);
    }

    public Optional<Player> getPlayerByUsername(String username) {
        return playerRepository.findByUsername(username);
    }

    public List<Player> getAllPlayers() {
        return playerRepository.findAllOrderByHighScoreDesc();
    }

    public List<Player> getLeaderboard() {
        return playerRepository.findTop10ByOrderByHighScoreDesc();
    }

    public Player updatePlayerStats(Long playerId, int score, int coins, boolean levelCompleted) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found: " + playerId));

        if (score > player.getHighScore()) {
            player.setHighScore(score);
        }
        player.setTotalCoins(player.getTotalCoins() + coins);
        player.setGamesPlayed(player.getGamesPlayed() + 1);
        if (levelCompleted) {
            player.setLevelsCompleted(player.getLevelsCompleted() + 1);
        }

        return playerRepository.save(player);
    }

    // ======= SCORE OPERATIONS =======

    public GameScore saveScore(Long playerId, int score, int coins, int enemies,
                               int level, boolean completed, long timeTaken) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found"));

        GameScore gameScore = new GameScore();
        gameScore.setPlayer(player);
        gameScore.setScore(score);
        gameScore.setCoinsCollected(coins);
        gameScore.setEnemiesDefeated(enemies);
        gameScore.setLevel(level);
        gameScore.setLevelCompleted(completed);
        gameScore.setTimeTaken(timeTaken);

        // Update player high score
        if (score > player.getHighScore()) {
            player.setHighScore(score);
            playerRepository.save(player);
        }
        player.setGamesPlayed(player.getGamesPlayed() + 1);
        player.setTotalCoins(player.getTotalCoins() + coins);
        if (completed) {
            player.setLevelsCompleted(player.getLevelsCompleted() + 1);
        }
        playerRepository.save(player);

        return gameScoreRepository.save(gameScore);
    }

    public List<GameScore> getPlayerScores(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        return gameScoreRepository.findByPlayerOrderByPlayedAtDesc(player);
    }

    public List<GameScore> getGlobalLeaderboard() {
        return gameScoreRepository.findTop10ByOrderByScoreDesc();
    }

    // ======= SAVE GAME OPERATIONS =======

    public SavedGame saveGame(Long playerId, int level, int lives, int score,
                              int coins, float x, float y, float z,
                              boolean superMario, int checkpoint) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found"));

        SavedGame savedGame = savedGameRepository.findByPlayer(player)
                .orElse(new SavedGame());

        savedGame.setPlayer(player);
        savedGame.setCurrentLevel(level);
        savedGame.setLives(lives);
        savedGame.setScore(score);
        savedGame.setCoins(coins);
        savedGame.setPosX(x);
        savedGame.setPosY(y);
        savedGame.setPosZ(z);
        savedGame.setSuperMario(superMario);
        savedGame.setCheckpointIndex(checkpoint);

        return savedGameRepository.save(savedGame);
    }

    public Optional<SavedGame> loadGame(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        return savedGameRepository.findByPlayer(player);
    }

    public void deleteSave(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        savedGameRepository.deleteByPlayer(player);
    }

    public boolean hasSavedGame(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        return savedGameRepository.existsByPlayer(player);
    }
}
