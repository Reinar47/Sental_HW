package ru.sental.mainmodulespringorm.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringorm.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringorm.model.dto.response.UserAccountResponse;
import ru.sental.mainmodulespringorm.model.dto.response.lists.UserAccountResponseList;
import ru.sental.mainmodulespringorm.model.entity.UserAccount;
import ru.sental.mainmodulespringorm.exception.EntityAlreadyExists;
import ru.sental.mainmodulespringorm.exception.ResourceNotFoundException;
import ru.sental.mainmodulespringorm.mapper.UserAccountMapper;
import ru.sental.mainmodulespringorm.repository.UserAccountRepository;
import ru.sental.mainmodulespringorm.service.UserService;
import ru.sental.mainmodulespringorm.utils.FindAndCheckService;
import ru.sental.mainmodulespringorm.utils.TypeEntityCheck;

import java.util.List;

import static ru.sental.mainmodulespringorm.utils.messages.ExceptionMessages.THIS_ENTITY_ALREADY_EXISTS;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserAccountRepository userAccountRepository;
    private final UserAccountMapper userAccountMapper;
    private final FindAndCheckService findAndCheckService;
    private final TypeEntityCheck typeEntityCheck;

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

        return userAccountMapper.toUserAccountResponse(userAccount);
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
