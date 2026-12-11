package ru.sental.mainmodulespringsecurity.repository;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.GameCharacter;

import java.util.List;
import java.util.Optional;

@Repository
public interface GameCharacterRepository {

    GameCharacter findGameCharacterAndArmorById(Long characterId);

    GameCharacter save(GameCharacter gameCharacter);

    List<GameCharacter> findAll();

    Optional<GameCharacter> findById(long id);

    void delete(long id);

    boolean existsById(long id);
}
