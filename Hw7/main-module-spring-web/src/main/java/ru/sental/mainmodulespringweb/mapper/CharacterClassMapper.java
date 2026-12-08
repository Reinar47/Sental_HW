package ru.sental.mainmodulespringweb.mapper;

import org.mapstruct.Mapper;
import ru.sental.mainmodulespringweb.model.dto.request.CharacterClassRequest;
import ru.sental.mainmodulespringweb.model.dto.response.CharacterClassResponse;
import ru.sental.mainmodulespringweb.model.entity.CharacterClass;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CharacterClassMapper {

    CharacterClass toNewCharacterClass(CharacterClassRequest characterClassRequest);

    CharacterClassResponse toCharacterClassResponse(CharacterClass characterClass);

    List<CharacterClassResponse> toCharacterClassResponseList(List<CharacterClass> characterClassList);
}
