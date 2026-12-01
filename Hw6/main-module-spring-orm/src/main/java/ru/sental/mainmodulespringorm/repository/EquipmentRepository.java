package ru.sental.mainmodulespringorm.repository;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringorm.model.entity.Equipment;

import java.util.List;
import java.util.Optional;

@Repository
public interface EquipmentRepository {

    Equipment save(Equipment equipment);

    List<Equipment> findAll();

    Optional<Equipment> findById(long id);

    void delete(long id);

    boolean existsById(long id);
}
