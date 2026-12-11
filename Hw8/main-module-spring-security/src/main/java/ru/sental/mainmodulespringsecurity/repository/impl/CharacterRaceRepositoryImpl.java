package ru.sental.mainmodulespringsecurity.repository.impl;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterRace;
import ru.sental.mainmodulespringsecurity.repository.CharacterRaceRepository;
import ru.sental.mainmodulespringsecurity.repository.dao.AbstractDao;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class CharacterRaceRepositoryImpl extends AbstractDao<CharacterRace, Long> implements CharacterRaceRepository {

    public CharacterRaceRepositoryImpl() {
        super(CharacterRace.class);
    }

    @Override
    public CharacterRace save(CharacterRace characterRace) {

        Objects.requireNonNull(characterRace, "characterRace must not be null");

        return saveEntity(characterRace);
    }

    @Override
    public List<CharacterRace> findAll() {

        return findAllEntities();
    }

    @Override
    public Optional<CharacterRace> findById(long id) {

        return findEntityById(id);
    }

    @Override
    public void delete(long id) {

        deleteEntityById(id);
    }

    @Override
    public boolean existsById(long id) {

        return existsEntityById(id);
    }
}
