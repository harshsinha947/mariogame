package com.mario.controller;

import com.mario.model.GameScore;
import com.mario.model.Player;
import com.mario.model.SavedGame;
import com.mario.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class GameController {

    @Autowired
    private GameService gameService;

    // ===== PLAYER ENDPOINTS =====

    @PostMapping("/player/login")
    public ResponseEntity<Map<String, Object>> loginOrRegister(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        if (username == null || username.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Username required"));
        }
        username = username.trim();
        if (username.length() < 2 || username.length() > 20) {
            return ResponseEntity.badRequest().body(Map.of("error", "Username must be 2-20 characters"));
        }

        Player player = gameService.getOrCreatePlayer(username);
        boolean hasSave = gameService.hasSavedGame(player.getId());

        Map<String, Object> resp = new HashMap<>();
        resp.put("id", player.getId());
        resp.put("username", player.getUsername());
        resp.put("highScore", player.getHighScore());
        resp.put("totalCoins", player.getTotalCoins());
        resp.put("gamesPlayed", player.getGamesPlayed());
        resp.put("levelsCompleted", player.getLevelsCompleted());
        resp.put("hasSavedGame", hasSave);
        resp.put("createdAt", player.getCreatedAt());
        resp.put("lastPlayed", player.getLastPlayed());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/player/{id}")
    public ResponseEntity<Map<String, Object>> getPlayer(@PathVariable Long id) {
        return gameService.getPlayerById(id)
                .map(player -> {
                    Map<String, Object> resp = new HashMap<>();
                    resp.put("id", player.getId());
                    resp.put("username", player.getUsername());
                    resp.put("highScore", player.getHighScore());
                    resp.put("totalCoins", player.getTotalCoins());
                    resp.put("gamesPlayed", player.getGamesPlayed());
                    resp.put("levelsCompleted", player.getLevelsCompleted());
                    resp.put("hasSavedGame", gameService.hasSavedGame(id));
                    return ResponseEntity.ok(resp);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/leaderboard")
    public ResponseEntity<List<Map<String, Object>>> getLeaderboard() {
        List<Player> players = gameService.getLeaderboard();
        List<Map<String, Object>> result = new ArrayList<>();
        int rank = 1;
        for (Player p : players) {
            Map<String, Object> entry = new HashMap<>();
            entry.put("rank", rank++);
            entry.put("username", p.getUsername());
            entry.put("highScore", p.getHighScore());
            entry.put("totalCoins", p.getTotalCoins());
            entry.put("levelsCompleted", p.getLevelsCompleted());
            result.add(entry);
        }
        return ResponseEntity.ok(result);
    }

    // ===== SCORE ENDPOINTS =====

    @PostMapping("/score/save")
    public ResponseEntity<Map<String, Object>> saveScore(@RequestBody Map<String, Object> body) {
        try {
            Long playerId = Long.parseLong(body.get("playerId").toString());
            int score = Integer.parseInt(body.get("score").toString());
            int coins = Integer.parseInt(body.get("coins").toString());
            int enemies = Integer.parseInt(body.get("enemiesDefeated").toString());
            int level = Integer.parseInt(body.get("level").toString());
            boolean completed = Boolean.parseBoolean(body.get("levelCompleted").toString());
            long timeTaken = Long.parseLong(body.get("timeTaken").toString());

            GameScore gs = gameService.saveScore(playerId, score, coins, enemies, level, completed, timeTaken);

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "scoreId", gs.getId(),
                    "message", "Score saved successfully"
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/score/player/{playerId}")
    public ResponseEntity<List<Map<String, Object>>> getPlayerScores(@PathVariable Long playerId) {
        List<GameScore> scores = gameService.getPlayerScores(playerId);
        List<Map<String, Object>> result = new ArrayList<>();
        for (GameScore gs : scores) {
            Map<String, Object> entry = new HashMap<>();
            entry.put("id", gs.getId());
            entry.put("score", gs.getScore());
            entry.put("coinsCollected", gs.getCoinsCollected());
            entry.put("enemiesDefeated", gs.getEnemiesDefeated());
            entry.put("level", gs.getLevel());
            entry.put("levelCompleted", gs.isLevelCompleted());
            entry.put("timeTaken", gs.getTimeTaken());
            entry.put("playedAt", gs.getPlayedAt());
            result.add(entry);
        }
        return ResponseEntity.ok(result);
    }

    // ===== SAVE GAME ENDPOINTS =====

    @PostMapping("/game/save")
    public ResponseEntity<Map<String, Object>> saveGame(@RequestBody Map<String, Object> body) {
        try {
            Long playerId = Long.parseLong(body.get("playerId").toString());
            int level = Integer.parseInt(body.get("currentLevel").toString());
            int lives = Integer.parseInt(body.get("lives").toString());
            int score = Integer.parseInt(body.get("score").toString());
            int coins = Integer.parseInt(body.get("coins").toString());
            float x = Float.parseFloat(body.get("posX").toString());
            float y = Float.parseFloat(body.get("posY").toString());
            float z = Float.parseFloat(body.get("posZ").toString());
            boolean superMario = Boolean.parseBoolean(body.get("isSuperMario").toString());
            int checkpoint = Integer.parseInt(body.get("checkpointIndex").toString());

            SavedGame saved = gameService.saveGame(playerId, level, lives, score,
                    coins, x, y, z, superMario, checkpoint);

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "saveId", saved.getId(),
                    "savedAt", saved.getSavedAt().toString(),
                    "message", "Game saved!"
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/game/load/{playerId}")
    public ResponseEntity<Map<String, Object>> loadGame(@PathVariable Long playerId) {
        return gameService.loadGame(playerId)
                .map(sg -> {
                    Map<String, Object> resp = new HashMap<>();
                    resp.put("found", true);
                    resp.put("currentLevel", sg.getCurrentLevel());
                    resp.put("lives", sg.getLives());
                    resp.put("score", sg.getScore());
                    resp.put("coins", sg.getCoins());
                    resp.put("posX", sg.getPosX());
                    resp.put("posY", sg.getPosY());
                    resp.put("posZ", sg.getPosZ());
                    resp.put("isSuperMario", sg.isSuperMario());
                    resp.put("checkpointIndex", sg.getCheckpointIndex());
                    resp.put("savedAt", sg.getSavedAt().toString());
                    return ResponseEntity.ok(resp);
                })
                .orElse(ResponseEntity.ok(Map.of("found", false)));
    }

    @DeleteMapping("/game/delete/{playerId}")
    public ResponseEntity<Map<String, Object>> deleteSave(@PathVariable Long playerId) {
        gameService.deleteSave(playerId);
        return ResponseEntity.ok(Map.of("success", true, "message", "Save deleted"));
    }

    // ===== HEALTH CHECK =====
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "game", "Mario 3D",
                "timestamp", System.currentTimeMillis()
        ));
    }
}
