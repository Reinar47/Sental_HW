package ru.sental.mainmodulespringweb.service;

import ru.sental.mainmodulespringweb.model.dto.request.WeaponRequest;
import ru.sental.mainmodulespringweb.model.dto.response.WeaponResponse;
import ru.sental.mainmodulespringweb.model.dto.response.lists.WeaponResponseList;

public interface WeaponService {

    WeaponResponse create(WeaponRequest request);

    WeaponResponse getById(long id);

    WeaponResponseList findAll();

    WeaponResponse update(long id, WeaponRequest request);

    void delete(long id);
}
