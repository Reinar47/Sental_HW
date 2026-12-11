package ru.sental.mainmodulespringsecurity.repository;

import org.springframework.stereotype.Repository;
import ru.sental.mainmodulespringsecurity.model.entity.UserAccount;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserAccountRepository {

    UserAccount save(UserAccount userAccount);

    Optional<UserAccount> findByEmail(String email);

    List<UserAccount> findAll();

    Optional<UserAccount> findUserAndHisCharactersById(Long userId);

    Optional<UserAccount> findUserAndHisMonstersById(Long userId);

    List<UserAccount> findUserByNickName(String nickName);

    Optional<UserAccount> findById(long id);

    void delete(long id);

    boolean existsById(long id);
}
