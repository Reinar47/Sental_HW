package ru.sental.mainmodulespringsecurity.service;

import ru.sental.mainmodulespringsecurity.model.dto.request.WeaponRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.WeaponResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.WeaponResponseList;

public interface WeaponService {

    WeaponResponse create(WeaponRequest request);

    WeaponResponse getById(long id);

    WeaponResponseList findAll();

    WeaponResponse update(long id, WeaponRequest request);

    void delete(long id);
}
