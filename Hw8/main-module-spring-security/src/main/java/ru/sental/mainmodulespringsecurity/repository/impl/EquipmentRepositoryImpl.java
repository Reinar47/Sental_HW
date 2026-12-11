package ru.sental.mainmodulespringsecurity.repository.impl;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.Equipment;
import ru.sental.mainmodulespringsecurity.repository.EquipmentRepository;
import ru.sental.mainmodulespringsecurity.repository.dao.AbstractDao;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class EquipmentRepositoryImpl extends AbstractDao<Equipment, Long> implements EquipmentRepository {

    public EquipmentRepositoryImpl() {
        super(Equipment.class);
    }

    @Override
    public Equipment save(Equipment equipment) {

        Objects.requireNonNull(equipment, "equipment must not be null");

        return saveEntity(equipment);
    }

    @Override
    public List<Equipment> findAll() {
        return findAllEntities();
    }

    @Override
    public Optional<Equipment> findById(long id)
    {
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
