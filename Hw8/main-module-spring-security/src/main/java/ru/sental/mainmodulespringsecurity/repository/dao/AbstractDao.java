package ru.sental.mainmodulespringsecurity.repository.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public abstract class AbstractDao<T, ID> {


    @PersistenceContext
    protected EntityManager entityManager;
    private final Class<T> entityClass;

    public T saveEntity(T entity) {
        if (entityManager.contains(entity)) {

            return entityManager.merge(entity);
        }
        entityManager.persist(entity);

        return entity;
    }

    public Optional<T> findEntityById(ID id) {

        return Optional.ofNullable(entityManager.find(entityClass, id));
    }

    public List<T> findAllEntities() {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> query = criteriaBuilder.createQuery(entityClass);
        Root<T> root = query.from(entityClass);
        query.select(root);

        return entityManager.createQuery(query).getResultList();
    }

    private void delete(T entity) {
        entityManager.remove(entity);
    }

    public void deleteEntityById(ID id) {

        findEntityById(id).ifPresent(this::delete);
    }

    public boolean existsEntityById(ID id) {

        return findEntityById(id).isPresent();
    }

    protected CriteriaBuilder criteriaBuilder() {

        return entityManager.getCriteriaBuilder();
    }

    protected EntityManager entityManager() {

        return entityManager;
    }
}
