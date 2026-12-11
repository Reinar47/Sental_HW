package ru.sental.mainmodulespringsecurity.repository;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.AbilityScores;

import java.util.List;
import java.util.Optional;

@Repository
public interface AbilityScoresRepository {

    AbilityScores save(AbilityScores abilityScores);

    List<AbilityScores> findAll();

    Optional<AbilityScores> findById(long id);

    void delete(long id);

    boolean existsById(long id);
}
