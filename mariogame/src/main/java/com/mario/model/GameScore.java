package com.mario.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "game_scores")
public class GameScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @Column(nullable = false)
    private int score;

    @Column(nullable = false)
    private int coinsCollected;

    @Column(nullable = false)
    private int enemiesDefeated;

    @Column(nullable = false)
    private int level;

    @Column(nullable = false)
    private boolean levelCompleted;

    @Column(nullable = false)
    private long timeTaken; // seconds

    @Column
    private LocalDateTime playedAt;

    @PrePersist
    protected void onCreate() {
        playedAt = LocalDateTime.now();
    }

    // Constructors
    public GameScore() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Player getPlayer() { return player; }
    public void setPlayer(Player player) { this.player = player; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public int getCoinsCollected() { return coinsCollected; }
    public void setCoinsCollected(int coinsCollected) { this.coinsCollected = coinsCollected; }

    public int getEnemiesDefeated() { return enemiesDefeated; }
    public void setEnemiesDefeated(int enemiesDefeated) { this.enemiesDefeated = enemiesDefeated; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public boolean isLevelCompleted() { return levelCompleted; }
    public void setLevelCompleted(boolean levelCompleted) { this.levelCompleted = levelCompleted; }

    public long getTimeTaken() { return timeTaken; }
    public void setTimeTaken(long timeTaken) { this.timeTaken = timeTaken; }

    public LocalDateTime getPlayedAt() { return playedAt; }
    public void setPlayedAt(LocalDateTime playedAt) { this.playedAt = playedAt; }
}
