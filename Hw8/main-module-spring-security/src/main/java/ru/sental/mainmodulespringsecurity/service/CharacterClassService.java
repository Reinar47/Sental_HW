package ru.sental.mainmodulespringsecurity.service;


import ru.sental.mainmodulespringsecurity.model.dto.request.CharacterClassRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.CharacterClassResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.CharacterClassResponseList;

public interface CharacterClassService {

    CharacterClassResponse create(CharacterClassRequest request);

    CharacterClassResponse getById(long id);

    CharacterClassResponseList findAll();

    CharacterClassResponse update(long id, CharacterClassRequest request);

    void delete(long id);
}
