package ru.sental.mainmodulespringsecurity.repository;


import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterRace;

import java.util.List;
import java.util.Optional;

@Repository
public interface CharacterRaceRepository {

    CharacterRace save(CharacterRace characterRace);

    List<CharacterRace> findAll();

    Optional<CharacterRace> findById(long id);

    void delete(long id);

    boolean existsById(long id);
}
