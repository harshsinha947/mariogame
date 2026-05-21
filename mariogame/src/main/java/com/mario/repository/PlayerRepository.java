package com.mario.repository;

import com.mario.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    Optional<Player> findByUsername(String username);
    boolean existsByUsername(String username);

    @Query("SELECT p FROM Player p ORDER BY p.highScore DESC")
    List<Player> findAllOrderByHighScoreDesc();

    @Query("SELECT p FROM Player p ORDER BY p.highScore DESC LIMIT 10")
    List<Player> findTop10ByOrderByHighScoreDesc();
}
