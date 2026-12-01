package ru.sental.mainmodulespringorm.repository.impl;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringorm.model.entity.Monster;
import ru.sental.mainmodulespringorm.repository.MonsterRepository;
import ru.sental.mainmodulespringorm.repository.dao.AbstractDao;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class MonsterRepositoryImpl extends AbstractDao<Monster, Long> implements MonsterRepository {

    public MonsterRepositoryImpl() {
        super(Monster.class);
    }

    @Override
    public Monster save(Monster monster) {

        Objects.requireNonNull(monster, "monster must not be null");

        return saveEntity(monster);
    }

    @Override
    public List<Monster> findAll() {
        return findAllEntities();
    }

    @Override
    public Optional<Monster> findById(long id) {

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
