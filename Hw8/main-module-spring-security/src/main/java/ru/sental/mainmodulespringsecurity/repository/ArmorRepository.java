package ru.sental.mainmodulespringsecurity.repository;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.Armor;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArmorRepository {

    Armor save(Armor armor);

    Armor findByIdWithCharacters(Long armorId);

    List<Armor> findAll();

    Optional<Armor> findById(long id);

    void delete(long id);

    boolean existsById(long id);
}
