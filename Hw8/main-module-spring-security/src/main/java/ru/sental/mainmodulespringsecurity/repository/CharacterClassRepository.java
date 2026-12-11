package ru.sental.mainmodulespringsecurity.repository;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterClass;

import java.util.List;
import java.util.Optional;

@Repository
public interface CharacterClassRepository {

    CharacterClass save(CharacterClass characterClass);

    List<CharacterClass> findAll();

    Optional<CharacterClass> findById(long id);

    void delete(long id);

    boolean existsById(long id);
}
