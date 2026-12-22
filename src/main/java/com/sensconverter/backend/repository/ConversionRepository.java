package com.sensconverter.backend.repository;

import com.sensconverter.backend.model.ConversionRecord;
import com.sensconverter.backend.model.GameType;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversionRepository extends JpaRepository<ConversionRecord, Long> {

    List<ConversionRecord> findAllByOrderByCreatedAtDesc();

    List<ConversionRecord> findBySourceGameAndTargetGame(GameType sourceGame, GameType targetGame);
}