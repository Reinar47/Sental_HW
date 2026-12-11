package ru.sental.mainmodulespringsecurity.service;


import ru.sental.mainmodulespringsecurity.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.UserAccountResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.UserAccountResponseList;

public interface UserService {

    UserAccountResponse create(UserAccountRequest request);

    UserAccountResponse findUserAndHisCharactersById(long userId);

    UserAccountResponseList findAllUsersByNickName(String nickName);

    UserAccountResponse getById(long id);

    UserAccountResponseList findAll();

    UserAccountResponse update(long id, UserAccountRequest request);

    void delete(long id);
}
