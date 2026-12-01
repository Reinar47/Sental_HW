package ru.sental.mainmodulespringorm.service;


import ru.sental.mainmodulespringorm.model.dto.request.CharacterRaceRequest;
import ru.sental.mainmodulespringorm.model.dto.response.CharacterRaceResponse;
import ru.sental.mainmodulespringorm.model.dto.response.lists.CharacterRaceResponseList;

public interface CharacterRaceService {

    CharacterRaceResponse create(CharacterRaceRequest request);

    CharacterRaceResponse getById(long id);

    CharacterRaceResponseList findAll();

    CharacterRaceResponse update(long id, CharacterRaceRequest request);

    void delete(long id);
}
