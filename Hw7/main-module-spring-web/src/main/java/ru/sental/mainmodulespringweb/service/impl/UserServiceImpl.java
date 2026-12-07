package ru.sental.mainmodulespringweb.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringweb.mapper.GameCharacterMapper;
import ru.sental.mainmodulespringweb.mapper.MonsterMapper;
import ru.sental.mainmodulespringweb.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringweb.model.dto.response.UserAccountResponse;
import ru.sental.mainmodulespringweb.model.dto.response.lists.UserAccountResponseList;
import ru.sental.mainmodulespringweb.model.entity.UserAccount;
import ru.sental.mainmodulespringweb.exception.EntityAlreadyExists;
import ru.sental.mainmodulespringweb.exception.ResourceNotFoundException;
import ru.sental.mainmodulespringweb.mapper.UserAccountMapper;
import ru.sental.mainmodulespringweb.repository.GameCharacterRepository;
import ru.sental.mainmodulespringweb.repository.MonsterRepository;
import ru.sental.mainmodulespringweb.repository.UserAccountRepository;
import ru.sental.mainmodulespringweb.service.UserService;
import ru.sental.mainmodulespringweb.utils.FindAndCheckService;
import ru.sental.mainmodulespringweb.utils.TypeEntityCheck;

import java.util.List;

import static ru.sental.mainmodulespringweb.utils.messages.ExceptionMessages.THIS_ENTITY_ALREADY_EXISTS;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserAccountRepository userAccountRepository;
    private final UserAccountMapper userAccountMapper;
    private final FindAndCheckService findAndCheckService;
    private final TypeEntityCheck typeEntityCheck;
    private final GameCharacterMapper gameCharacterMapper;
    private final MonsterMapper monsterMapper;
    private final GameCharacterRepository gameCharacterRepository;
    private final MonsterRepository monsterRepository;


    @Override
    @Transactional
    public UserAccountResponse create(UserAccountRequest request) {

        if (userAccountRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EntityAlreadyExists("User." + THIS_ENTITY_ALREADY_EXISTS + "email: " + request.getEmail());
        }

        UserAccount userAccount = userAccountMapper.toUserAccountEntity(request);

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
