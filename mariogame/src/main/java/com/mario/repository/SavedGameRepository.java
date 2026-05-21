package com.mario.repository;

import com.mario.model.Player;
import com.mario.model.SavedGame;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SavedGameRepository extends JpaRepository<SavedGame, Long> {
    Optional<SavedGame> findByPlayer(Player player);
    boolean existsByPlayer(Player player);
    void deleteByPlayer(Player player);
}
