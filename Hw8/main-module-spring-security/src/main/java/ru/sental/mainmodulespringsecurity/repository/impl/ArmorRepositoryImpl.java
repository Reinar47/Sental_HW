package ru.sental.mainmodulespringsecurity.repository.impl;

import jakarta.persistence.EntityGraph;
import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.Armor;
import ru.sental.mainmodulespringsecurity.repository.ArmorRepository;
import ru.sental.mainmodulespringsecurity.repository.dao.AbstractDao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;


@Repository
public class ArmorRepositoryImpl extends AbstractDao<Armor, Long> implements ArmorRepository {

    public ArmorRepositoryImpl() {
        super(Armor.class);
    }

    @Override
    public Armor save(Armor armor) {

        Objects.requireNonNull(armor, "armor must not be null");

        return saveEntity(armor);
    }

    /**
     * EntityGraph: загружаем Armor вместе с коллекцией GameCharacter.
     */
    @Override
    public Armor findByIdWithCharacters(Long armorId) {
        EntityGraph<?> graph = entityManager().getEntityGraph("Armor.withCharacters");

        Map<String, Object> hints = new HashMap<>();
        hints.put("jakarta.persistence.fetchgraph", graph);

        return entityManager().find(Armor.class, armorId, hints);
    }

    @Override
    public List<Armor> findAll() {

        return findAllEntities();
    }

    @Override
    public Optional<Armor> findById(long id) {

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
