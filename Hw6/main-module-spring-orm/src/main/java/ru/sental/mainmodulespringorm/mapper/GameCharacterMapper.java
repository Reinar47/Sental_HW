package ru.sental.mainmodulespringorm.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.sental.mainmodulespringorm.model.dto.request.GameCharacterRequest;
import ru.sental.mainmodulespringorm.model.dto.response.GameCharacterResponse;
import ru.sental.mainmodulespringorm.model.entity.GameCharacter;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GameCharacterMapper {

    @Mapping(target = "characterDeleted", constant = "false")
    GameCharacter toNewGameCharacter(GameCharacterRequest gameCharacterRequest);

    GameCharacterResponse toGameCharacterResponse(GameCharacter gameCharacter);

    List<GameCharacterResponse> toGameCharacterResponseList(List<GameCharacter> gameCharacterList);

}
