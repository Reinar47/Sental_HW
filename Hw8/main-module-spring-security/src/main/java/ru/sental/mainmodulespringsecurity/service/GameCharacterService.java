package ru.sental.mainmodulespringsecurity.service;

import ru.sental.mainmodulespringsecurity.model.dto.request.GameCharacterRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.GameCharacterResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.GameCharacterResponseList;

public interface GameCharacterService {

    GameCharacterResponse createGameCharacter(GameCharacterRequest gameCharacterRequest);

    GameCharacterResponse findGameCharacterAndArmorById(long characterId);

    GameCharacterResponse gameCharacterGetById(long characterId);

    GameCharacterResponseList findAllGameCharacters();

    GameCharacterResponse updateGameCharacter(long characterId, GameCharacterRequest request);

    void deleteGameCharacter(long characterId);
}
