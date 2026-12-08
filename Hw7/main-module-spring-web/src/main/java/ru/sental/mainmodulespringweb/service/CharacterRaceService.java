package ru.sental.mainmodulespringweb.service;


import ru.sental.mainmodulespringweb.model.dto.request.CharacterRaceRequest;
import ru.sental.mainmodulespringweb.model.dto.response.CharacterRaceResponse;
import ru.sental.mainmodulespringweb.model.dto.response.lists.CharacterRaceResponseList;

public interface CharacterRaceService {

    CharacterRaceResponse create(CharacterRaceRequest request);

    CharacterRaceResponse getById(long id);

    CharacterRaceResponseList findAll();

    CharacterRaceResponse update(long id, CharacterRaceRequest request);

    void delete(long id);
}
