package ru.sental.mainmodulespringsecurity.repository.impl;

import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.GameCharacter;
import ru.sental.mainmodulespringsecurity.repository.GameCharacterRepository;
import ru.sental.mainmodulespringsecurity.repository.dao.AbstractDao;

import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Repository
public class GameCharacterRepositoryImpl extends AbstractDao<GameCharacter, Long> implements GameCharacterRepository {

    public GameCharacterRepositoryImpl() {
        super(GameCharacter.class);
    }

    @Override
    public GameCharacter save(GameCharacter gameCharacter) {

        Objects.requireNonNull(gameCharacter, "gameCharacter must not be null");

        return saveEntity(gameCharacter);
    }

    /**
     * JPQL fetch join: персонаж + его броня одним запросом.
     */
    @Override
    public GameCharacter findGameCharacterAndArmorById(Long characterId) {
        String jpql = """
                SELECT gc FROM GameCharacter gc
                LEFT JOIN FETCH gc.armor
                WHERE gc.characterId = :id
                """;

        TypedQuery<GameCharacter> query = entityManager().createQuery(jpql, GameCharacter.class);
        query.setParameter("id", characterId);

        return query.getSingleResult();
    }


    @Override
    public List<GameCharacter> findAll() {

        return findAllEntities();

    }

    @Override
    public Optional<GameCharacter> findById(long id) {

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
