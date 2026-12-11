package ru.sental.mainmodulespringsecurity.mapper;

import org.mapstruct.Mapper;
import ru.sental.mainmodulespringsecurity.model.dto.request.CharacterRaceRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.CharacterRaceResponse;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterRace;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CharacterRaceMapper {

    CharacterRace toNewCharacterRace(CharacterRaceRequest characterRaceRequest);

    CharacterRaceResponse toCharacterRaceResponse(CharacterRace characterRace);

    List<CharacterRaceResponse> toCharacterRaceResponseList(List<CharacterRace> characterRaceList);

}
