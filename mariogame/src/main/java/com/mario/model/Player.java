package com.mario.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "players")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private int highScore = 0;

    @Column(nullable = false)
    private int totalCoins = 0;

    @Column(nullable = false)
    private int livesRecord = 3;

    @Column(nullable = false)
    private int gamesPlayed = 0;

    @Column(nullable = false)
    private int levelsCompleted = 0;

    @Column
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime lastPlayed;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        lastPlayed = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        lastPlayed = LocalDateTime.now();
    }

    // Constructors
    public Player() {}

    public Player(String username) {
        this.username = username;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public int getHighScore() { return highScore; }
    public void setHighScore(int highScore) { this.highScore = highScore; }

    public int getTotalCoins() { return totalCoins; }
    public void setTotalCoins(int totalCoins) { this.totalCoins = totalCoins; }

    public int getLivesRecord() { return livesRecord; }
    public void setLivesRecord(int livesRecord) { this.livesRecord = livesRecord; }

    public int getGamesPlayed() { return gamesPlayed; }
    public void setGamesPlayed(int gamesPlayed) { this.gamesPlayed = gamesPlayed; }

    public int getLevelsCompleted() { return levelsCompleted; }
    public void setLevelsCompleted(int levelsCompleted) { this.levelsCompleted = levelsCompleted; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getLastPlayed() { return lastPlayed; }
    public void setLastPlayed(LocalDateTime lastPlayed) { this.lastPlayed = lastPlayed; }
}
