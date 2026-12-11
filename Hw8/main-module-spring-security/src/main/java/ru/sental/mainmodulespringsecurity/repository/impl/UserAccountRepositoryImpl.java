package ru.sental.mainmodulespringsecurity.repository.impl;

import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.UserAccount;
import ru.sental.mainmodulespringsecurity.model.entity.UserAccount_;
import ru.sental.mainmodulespringsecurity.repository.UserAccountRepository;
import ru.sental.mainmodulespringsecurity.repository.dao.AbstractDao;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class UserAccountRepositoryImpl extends AbstractDao<UserAccount, Long> implements UserAccountRepository {

    public UserAccountRepositoryImpl() {
        super(UserAccount.class);
    }

    @Override
    public UserAccount save(UserAccount user) {

        Objects.requireNonNull(user, "user must not be null");

        return saveEntity(user);
    }

    /**
     * Criteria API: Находим пользователя и всех его персонажей
     */
    @Override
    public Optional<UserAccount> findUserAndHisCharactersById(Long userId) {
        CriteriaBuilder criteriaBuilder = criteriaBuilder();
        CriteriaQuery<UserAccount> criteriaQuery = criteriaBuilder.createQuery(UserAccount.class);

        Root<UserAccount> root = criteriaQuery.from(UserAccount.class);
        root.fetch(UserAccount_.gameCharacters, JoinType.LEFT);

        criteriaQuery.select(root).distinct(true)
                .where(criteriaBuilder.equal(root.get(UserAccount_.userId), userId));

        UserAccount singleResult = entityManager().createQuery(criteriaQuery).getSingleResult();

        return Optional.ofNullable(singleResult);
    }

    @Override
    public Optional<UserAccount> findUserAndHisMonstersById(Long userId) {
        CriteriaBuilder criteriaBuilder = criteriaBuilder();
        CriteriaQuery<UserAccount> criteriaQuery = criteriaBuilder.createQuery(UserAccount.class);

        Root<UserAccount> root = criteriaQuery.from(UserAccount.class);
        root.fetch(UserAccount_.monsters, JoinType.LEFT);

        criteriaQuery.select(root).distinct(true)
                .where(criteriaBuilder.equal(root.get(UserAccount_.userId), userId));

        UserAccount singleResult = entityManager().createQuery(criteriaQuery).getSingleResult();

        return Optional.ofNullable(singleResult);
    }

    /**
     * Criteria API: Находим юзера по никнейму
     */
    @Override
    public List<UserAccount> findUserByNickName(String nickName) {
        CriteriaBuilder criteriaBuilder = criteriaBuilder();
        CriteriaQuery<UserAccount> criteriaQuery = criteriaBuilder.createQuery(UserAccount.class);
        Root<UserAccount> root = criteriaQuery.from(UserAccount.class);
        criteriaQuery.select(root).where(criteriaBuilder.equal(root.get(UserAccount_.nickName), nickName));

        return entityManager().createQuery(criteriaQuery).getResultList();
    }

    @Override
    public Optional<UserAccount> findById(long id) {

        UserAccount userAccountWithCharacters = findUserAndHisCharactersById(id).get();
        UserAccount userAccountWithMonsters = findUserAndHisMonstersById(id).get();

        userAccountWithCharacters.setMonsters(userAccountWithMonsters.getMonsters());


        return Optional.of(userAccountWithCharacters);
    }

    @Override
    public Optional<UserAccount> findByEmail(String email) {

        TypedQuery<UserAccount> query = entityManager().createQuery(
                "SELECT userAccount " +
                        "FROM UserAccount userAccount " +
                        "WHERE userAccount.email = :email",
                UserAccount.class);
        query.setParameter("email", email);

        return query.getResultStream().findFirst();
    }

    @Override
    public List<UserAccount> findAll() {

        return findAllEntities();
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
