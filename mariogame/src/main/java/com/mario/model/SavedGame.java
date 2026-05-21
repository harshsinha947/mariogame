package com.mario.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "saved_games")
public class SavedGame {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @Column(nullable = false)
    private int currentLevel;

    @Column(nullable = false)
    private int lives;

    @Column(nullable = false)
    private int score;

    @Column(nullable = false)
    private int coins;

    @Column(nullable = false)
    private float posX;

    @Column(nullable = false)
    private float posY;

    @Column(nullable = false)
    private float posZ;

    @Column(nullable = false)
    private boolean isSuperMario;

    @Column(nullable = false)
    private int checkpointIndex;

    @Column
    private LocalDateTime savedAt;

    @PrePersist
    @PreUpdate
    protected void onSave() {
        savedAt = LocalDateTime.now();
    }

    // Constructors
    public SavedGame() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Player getPlayer() { return player; }
    public void setPlayer(Player player) { this.player = player; }

    public int getCurrentLevel() { return currentLevel; }
    public void setCurrentLevel(int currentLevel) { this.currentLevel = currentLevel; }

    public int getLives() { return lives; }
    public void setLives(int lives) { this.lives = lives; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public int getCoins() { return coins; }
    public void setCoins(int coins) { this.coins = coins; }

    public float getPosX() { return posX; }
    public void setPosX(float posX) { this.posX = posX; }

    public float getPosY() { return posY; }
    public void setPosY(float posY) { this.posY = posY; }

    public float getPosZ() { return posZ; }
    public void setPosZ(float posZ) { this.posZ = posZ; }

    public boolean isSuperMario() { return isSuperMario; }
    public void setSuperMario(boolean superMario) { isSuperMario = superMario; }

    public int getCheckpointIndex() { return checkpointIndex; }
    public void setCheckpointIndex(int checkpointIndex) { this.checkpointIndex = checkpointIndex; }

    public LocalDateTime getSavedAt() { return savedAt; }
    public void setSavedAt(LocalDateTime savedAt) { this.savedAt = savedAt; }
}
