package ru.sental.mainmodulespringsecurity.service;

import ru.sental.mainmodulespringsecurity.model.dto.request.MonsterRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.MonsterResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.MonsterResponseList;

public interface MonsterService {

    MonsterResponse create(MonsterRequest request);

    MonsterResponse getById(long id);

    MonsterResponseList findAll();

    MonsterResponse update(long id, MonsterRequest request);

    void delete(long id);
}
