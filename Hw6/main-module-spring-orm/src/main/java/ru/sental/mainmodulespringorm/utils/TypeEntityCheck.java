package ru.sental.mainmodulespringorm.utils;

import ru.sental.mainmodulespringorm.model.constant.UserRole;
import ru.sental.mainmodulespringorm.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringorm.model.entity.UserAccount;

public interface TypeEntityCheck {
    UserRole checkUserRole(UserAccountRequest userAccountRequest, UserAccount existingUser);
}
