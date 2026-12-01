package ru.sental.mainmodulespringorm.service;

import ru.sental.mainmodulespringorm.model.dto.request.GameCharacterRequest;
import ru.sental.mainmodulespringorm.model.dto.response.GameCharacterResponse;
import ru.sental.mainmodulespringorm.model.dto.response.lists.GameCharacterResponseList;

public interface GameCharacterService {

    GameCharacterResponse createGameCharacter(GameCharacterRequest gameCharacterRequest);

    GameCharacterResponse findGameCharacterAndArmorById(long characterId);

    GameCharacterResponse gameCharacterGetById(long characterId);

    GameCharacterResponseList findAllGameCharacters();

    GameCharacterResponse updateGameCharacter(long characterId, GameCharacterRequest request);

    void deleteGameCharacter(long characterId);
}
