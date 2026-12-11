package ru.sental.mainmodulespringsecurity.repository.impl;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.AbilityScores;
import ru.sental.mainmodulespringsecurity.repository.AbilityScoresRepository;
import ru.sental.mainmodulespringsecurity.repository.dao.AbstractDao;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class AbilityScoresRepositoryImpl extends AbstractDao<AbilityScores, Long> implements AbilityScoresRepository {

    public AbilityScoresRepositoryImpl() {
        super(AbilityScores.class);
    }

    @Override
    public AbilityScores save(AbilityScores abilityScores) {

        Objects.requireNonNull(abilityScores, "abilityScores must not be null");

        return saveEntity(abilityScores);
    }

    @Override
    public List<AbilityScores> findAll() {

        return findAllEntities();
    }

    @Override
    public Optional<AbilityScores> findById(long id) {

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
