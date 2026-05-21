package com.mario.repository;

import com.mario.model.GameScore;
import com.mario.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameScoreRepository extends JpaRepository<GameScore, Long> {
    List<GameScore> findByPlayerOrderByPlayedAtDesc(Player player);
    List<GameScore> findByPlayerOrderByScoreDesc(Player player);

    @Query("SELECT gs FROM GameScore gs ORDER BY gs.score DESC LIMIT 10")
    List<GameScore> findTop10ByOrderByScoreDesc();

    @Query("SELECT gs FROM GameScore gs WHERE gs.player = :player ORDER BY gs.playedAt DESC LIMIT 5")
    List<GameScore> findRecentByPlayer(Player player);
}
