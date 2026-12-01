package ru.sental.mainmodulespringorm.service;

import ru.sental.mainmodulespringorm.model.dto.request.MonsterRequest;
import ru.sental.mainmodulespringorm.model.dto.response.MonsterResponse;
import ru.sental.mainmodulespringorm.model.dto.response.lists.MonsterResponseList;

public interface MonsterService {

    MonsterResponse create(MonsterRequest request);

    MonsterResponse getById(long id);

    MonsterResponseList findAll();

    MonsterResponse update(long id, MonsterRequest request);

    void delete(long id);
}
