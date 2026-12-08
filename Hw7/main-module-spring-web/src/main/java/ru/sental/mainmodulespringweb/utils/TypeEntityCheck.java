package ru.sental.mainmodulespringweb.utils;

import ru.sental.mainmodulespringweb.model.constant.UserRole;
import ru.sental.mainmodulespringweb.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringweb.model.entity.UserAccount;

public interface TypeEntityCheck {
    UserRole checkUserRole(UserAccountRequest userAccountRequest, UserAccount existingUser);
}
