package ru.sental.mainmodulespringsecurity.service;


import ru.sental.mainmodulespringsecurity.model.dto.request.CharacterRaceRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.CharacterRaceResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.CharacterRaceResponseList;

public interface CharacterRaceService {

    CharacterRaceResponse create(CharacterRaceRequest request);

    CharacterRaceResponse getById(long id);

    CharacterRaceResponseList findAll();

    CharacterRaceResponse update(long id, CharacterRaceRequest request);

    void delete(long id);
}
