package ru.sental.mainmodulespringsecurity.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.sental.mainmodulespringsecurity.model.dto.request.GameCharacterRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.GameCharacterResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.shortResponses.GameCharacterShortResponse;
import ru.sental.mainmodulespringsecurity.model.entity.GameCharacter;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GameCharacterMapper {

    @Mapping(target = "characterDeleted", constant = "false")
    GameCharacter toNewGameCharacter(GameCharacterRequest gameCharacterRequest);

    GameCharacterResponse toGameCharacterResponse(GameCharacter gameCharacter);

    @Mapping(target = "characterRace", source = "characterRace.raceName")
    @Mapping(target = "characterClass", source = "characterClass.className")
    @Mapping(target = "userAccountId", source = "userAccount.userId")
    GameCharacterShortResponse toGameCharacterShortResponse(GameCharacter gameCharacter);

    List<GameCharacterShortResponse> toGameCharacterShortResponseList(List<GameCharacter> gameCharacterList);

    List<GameCharacterResponse> toGameCharacterResponseList(List<GameCharacter> gameCharacterList);

}
