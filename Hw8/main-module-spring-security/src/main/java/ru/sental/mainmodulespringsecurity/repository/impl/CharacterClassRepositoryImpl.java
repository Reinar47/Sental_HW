package ru.sental.mainmodulespringsecurity.repository.impl;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterClass;
import ru.sental.mainmodulespringsecurity.repository.CharacterClassRepository;
import ru.sental.mainmodulespringsecurity.repository.dao.AbstractDao;

import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Repository
public class CharacterClassRepositoryImpl extends AbstractDao<CharacterClass, Long> implements CharacterClassRepository {

    public CharacterClassRepositoryImpl() {
        super(CharacterClass.class);
    }

    @Override
    public CharacterClass save(CharacterClass characterClass) {

        Objects.requireNonNull(characterClass, "characterClass must not be null");

        return saveEntity(characterClass);
    }

    @Override
    public List<CharacterClass> findAll() {
        return findAllEntities();
    }

    @Override
    public Optional<CharacterClass> findById(long id) {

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
