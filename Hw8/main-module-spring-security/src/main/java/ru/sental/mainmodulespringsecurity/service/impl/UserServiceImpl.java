package ru.sental.mainmodulespringsecurity.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringsecurity.mapper.GameCharacterMapper;
import ru.sental.mainmodulespringsecurity.mapper.MonsterMapper;
import ru.sental.mainmodulespringsecurity.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.UserAccountResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.UserAccountResponseList;
import ru.sental.mainmodulespringsecurity.model.entity.UserAccount;
import ru.sental.mainmodulespringsecurity.exception.EntityAlreadyExists;
import ru.sental.mainmodulespringsecurity.exception.ResourceNotFoundException;
import ru.sental.mainmodulespringsecurity.mapper.UserAccountMapper;
import ru.sental.mainmodulespringsecurity.repository.UserAccountRepository;
import ru.sental.mainmodulespringsecurity.service.UserService;
import ru.sental.mainmodulespringsecurity.utils.FindAndCheckService;
import ru.sental.mainmodulespringsecurity.utils.TypeEntityCheck;

import java.util.List;

import static ru.sental.mainmodulespringsecurity.utils.messages.ExceptionMessages.THIS_ENTITY_ALREADY_EXISTS;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserAccountRepository userAccountRepository;
    private final UserAccountMapper userAccountMapper;
    private final FindAndCheckService findAndCheckService;
    private final TypeEntityCheck typeEntityCheck;
    private final GameCharacterMapper gameCharacterMapper;
    private final MonsterMapper monsterMapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    @Transactional
    public UserAccountResponse create(UserAccountRequest request) {

        if (userAccountRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EntityAlreadyExists("User." + THIS_ENTITY_ALREADY_EXISTS + "email: " + request.getEmail());
        }

        UserAccount userAccount = userAccountMapper.toUserAccountEntity(request);
        userAccount.setPassword(passwordEncoder.encode(request.getPassword()));

        UserAccount saved = userAccountRepository.save(userAccount);

        return userAccountMapper.toUserAccountResponse(saved);
    }

    @Override
    public UserAccountResponse findUserAndHisCharactersById(long userId) {

        UserAccount userAccount = userAccountRepository.findUserAndHisCharactersById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("UserAccount not found by id"));

        return userAccountMapper.toUserAccountResponse(userAccount);
    }

    @Override
    public UserAccountResponseList findAllUsersByNickName(String nickName){

        List<UserAccountResponse> userAccountResponseList =
                userAccountMapper.toUserAccountResponseList(userAccountRepository.findUserByNickName(nickName));

        return new UserAccountResponseList(userAccountResponseList);
    }


    @Override
    public UserAccountResponse getById(long id) {

        UserAccount userAccount = findAndCheckService.findAndCheckUser(id);

        UserAccountResponse userAccountResponse = userAccountMapper.toUserAccountResponse(userAccount);

        userAccountResponse.setGameCharacters(
                gameCharacterMapper.toGameCharacterShortResponseList(userAccount.getGameCharacters()));

        userAccountResponse.setMonsters(monsterMapper.toMonsterShortResponseList(userAccount.getMonsters()));

        return userAccountResponse;
    }

    @Override
    public UserAccountResponseList findAll() {

        List<UserAccount> userAccounts = userAccountRepository.findAll();

        List<UserAccountResponse> userAccountResponseList = userAccountMapper.toUserAccountResponseList(userAccounts);

        return new UserAccountResponseList(userAccountResponseList);
    }

    @Override
    @Transactional
    public UserAccountResponse update(long id, UserAccountRequest request) {

        UserAccount existingUser = findAndCheckService.findAndCheckUser(id);

        existingUser.setNickName(request.getNickName());
        existingUser.setFirstName(request.getFirstName());
        existingUser.setLastName(request.getLastName());
        existingUser.setPassword(request.getPassword());
        existingUser.setUserRole(typeEntityCheck.checkUserRole(request, existingUser));
        existingUser.setEmail(request.getEmail());

        userAccountRepository.save(existingUser);

        return userAccountMapper.toUserAccountResponse(existingUser);
    }

    @Override
    @Transactional
    public void delete(long id) {

        UserAccount user = findAndCheckService.findAndCheckUser(id);
        userAccountRepository.delete(user.getUserId());
    }

}
