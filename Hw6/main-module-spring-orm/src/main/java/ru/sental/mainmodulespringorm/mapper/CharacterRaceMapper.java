package ru.sental.mainmodulespringorm.mapper;

import org.mapstruct.Mapper;
import ru.sental.mainmodulespringorm.model.dto.request.CharacterRaceRequest;
import ru.sental.mainmodulespringorm.model.dto.response.CharacterRaceResponse;
import ru.sental.mainmodulespringorm.model.entity.CharacterRace;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CharacterRaceMapper {

    CharacterRace toNewCharacterRace(CharacterRaceRequest characterRaceRequest);

    CharacterRaceResponse toCharacterRaceResponse(CharacterRace characterRace);

    List<CharacterRaceResponse> toCharacterRaceResponseList(List<CharacterRace> characterRaceList);

}
