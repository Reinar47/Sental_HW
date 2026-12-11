package ru.sental.mainmodulespringsecurity.utils;

import ru.sental.mainmodulespringsecurity.model.constant.UserRole;
import ru.sental.mainmodulespringsecurity.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringsecurity.model.entity.UserAccount;

public interface TypeEntityCheck {
    UserRole checkUserRole(UserAccountRequest userAccountRequest, UserAccount existingUser);
}
