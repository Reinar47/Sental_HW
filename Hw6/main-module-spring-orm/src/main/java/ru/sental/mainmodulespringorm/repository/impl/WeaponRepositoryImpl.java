package ru.sental.mainmodulespringorm.repository.impl;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringorm.model.entity.Weapon;
import ru.sental.mainmodulespringorm.repository.WeaponRepository;
import ru.sental.mainmodulespringorm.repository.dao.AbstractDao;

import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Repository
public class WeaponRepositoryImpl extends AbstractDao<Weapon, Long> implements WeaponRepository {

    public WeaponRepositoryImpl() {
        super(Weapon.class);
    }

    @Override
    public Weapon save(Weapon weapon) {

        Objects.requireNonNull(weapon, "weapon must not be null");

        return saveEntity(weapon);
    }

    @Override
    public List<Weapon> findAll() {

        return findAllEntities();
    }

    @Override
    public Optional<Weapon> findById(long id) {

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
