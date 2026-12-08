package ru.sental.mainmodulespringweb.repository;


import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringweb.model.entity.Weapon;

import java.util.List;
import java.util.Optional;

@Repository
public interface WeaponRepository {

    Weapon save(Weapon weapon);

    List<Weapon> findAll();

    Optional<Weapon> findById(long id);

    void delete(long id);

    boolean existsById(long id);
}
