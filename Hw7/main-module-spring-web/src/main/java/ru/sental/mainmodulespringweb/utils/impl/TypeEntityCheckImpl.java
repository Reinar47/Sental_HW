package ru.sental.mainmodulespringweb.utils.impl;

import org.springframework.stereotype.Component;
import ru.sental.mainmodulespringweb.model.constant.UserRole;
import ru.sental.mainmodulespringweb.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringweb.model.entity.UserAccount;
import ru.sental.mainmodulespringweb.exception.WrongTypeException;
import ru.sental.mainmodulespringweb.utils.TypeEntityCheck;

/**
 * Пока тут только один метод, но впоследствии класс будет наполнятся проверками типов других сущностей
 */
@Component
public class TypeEntityCheckImpl implements TypeEntityCheck {

    @Override
    public UserRole checkUserRole(UserAccountRequest userAccountRequest, UserAccount existingUser) {
        if (userAccountRequest.getUserRole() == null) {

            return existingUser.getUserRole();
        }
        if (!userAccountRequest.getUserRole().equalsIgnoreCase("PLAYER") &&
                !userAccountRequest.getUserRole().equalsIgnoreCase("GAME_MASTER")) {

            throw new WrongTypeException("Wrong type of user role, user role must be PLAYER or GAME_MASTER");
        }
        String role = userAccountRequest.getUserRole();

        return UserRole.valueOf(role);
    }
}
