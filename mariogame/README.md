# 🍄 Mario 3D Adventure - Spring Boot Game

A full 3D Mario-style platformer game built with **Spring Boot** (Java backend) and **Three.js** (3D frontend).

---

## 🎮 Features

- **Full 3D gameplay** — Three.js renderer with shadows, fog, particles
- **3 levels** — Plains, Sky World, Castle
- **Characters** — Mario with hat, overalls, mustache; Goombas with patrol AI
- **Game mechanics** — Jump, sprint, stomp enemies, collect coins, mushroom power-ups
- **Checkpoints** — Mid-level save points
- **Question blocks** — Hit from below for coins or mushrooms
- **Super Mario** — Grow big after mushroom, shrink on hit
- **HUD** — Score, lives, coins, level, timer
- **Minimap** — Live minimap showing platforms, coins, enemies
- **Score popups** — Floating +score text
- **Particles** — Visual effects for stomps, coin collection, deaths
- **Player Profiles** — Persistent player data with high scores
- **Save/Load** — Save game state to H2 database, load on continue
- **Leaderboard** — Top 10 players by score
- **Auto-save** — Saves every 60 seconds while playing

---

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Steps

```bash
# 1. Navigate to the project folder
cd mario-game

# 2. Build and run
mvn spring-boot:run

# 3. Open your browser
http://localhost:8080
```

### Or build a JAR:
```bash
mvn clean package
java -jar target/mario-game-1.0.0.jar
```

---

## 🕹️ Controls

| Key | Action |
|-----|--------|
| W / ↑ | Move Forward |
| S / ↓ | Move Backward |
| A / ← | Move Left |
| D / → | Move Right |
| SPACE | Jump |
| SHIFT | Sprint |
| ESC | Pause |
| S + SPACE | Quick Save |
| Mouse Drag | Rotate Camera |
| Mouse Wheel | Zoom Camera |

---

## 🗄️ Database

Uses **H2 embedded database** stored locally at `./mario-game-data.mv.db`

- No setup required — auto-created on first run
- Data persists between sessions
- View database at: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:file:./mario-game-data`
  - Username: `sa`, Password: (empty)

### Tables:
- `PLAYERS` — player profiles, scores, stats
- `GAME_SCORES` — individual game session scores
- `SAVED_GAMES` — saved game states

---

## 🔌 API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/player/login` | Login or register |
| GET | `/api/player/{id}` | Get player data |
| GET | `/api/leaderboard` | Top 10 players |
| POST | `/api/score/save` | Save a game score |
| GET | `/api/score/player/{id}` | Get player's scores |
| POST | `/api/game/save` | Save game state |
| GET | `/api/game/load/{id}` | Load saved game |
| DELETE | `/api/game/delete/{id}` | Delete save |
| GET | `/api/health` | Health check |

---

## 📁 Project Structure

```
mario-game/
├── src/main/java/com/mario/
│   ├── MarioGameApplication.java     # Main entry point
│   ├── controller/
│   │   ├── GameController.java       # REST API
│   │   └── WebConfig.java            # Static resources
│   ├── model/
│   │   ├── Player.java               # Player entity
│   │   ├── GameScore.java            # Score entity
│   │   └── SavedGame.java            # Save entity
│   ├── repository/
│   │   ├── PlayerRepository.java
│   │   ├── GameScoreRepository.java
│   │   └── SavedGameRepository.java
│   └── service/
│       └── GameService.java          # Business logic
└── src/main/resources/
    ├── application.properties        # Config
    └── static/
        └── index.html                # 3D Game (Three.js)
```

---

## 🎯 Gameplay Tips

- **Stomp** Goombas by jumping on top of them (+200 pts)
- **Hit question blocks** from below to reveal coins/mushrooms
- **Collect 100 coins** for an extra life
- **Mushroom** makes you Super Mario — you can take 1 hit
- **Checkpoints** (green flags) save your respawn point
- **Save regularly** with ESC → Save Game, or S+Space
- Reach the **flag** at the end of each level to advance

---

## 💡 Notes

- The game runs entirely in the browser — no plugins needed
- Three.js is loaded from CDN
- All game data is stored locally via Spring Boot + H2
- Touch/mobile: tap JUMP button shown on touchscreen devices
