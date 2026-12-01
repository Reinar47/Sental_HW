package ru.sental.mainmodulespringorm.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.sental.mainmodulespringorm.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringorm.service.UserService;
import ru.sental.mainmodulespringorm.utils.Utils;


@Component
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final Utils utils;

    public String create(UserAccountRequest request) {

        return utils.toJson(userService.create(request));
    }

    public String getById(long id) {

        return utils.toJson(userService.getById(id));
    }

    public String findAll() {

        return utils.toJson(userService.findAll());
    }

    public String update(long id, UserAccountRequest request) {

        return utils.toJson(userService.update(id, request));
    }

    public String delete(long id) {
        userService.delete(id);
        return "{\"deleted\":true,\"id\":" + id + "}";
    }
}
