package ru.sental.mainmodulespringorm.mapper;

import org.mapstruct.Mapper;
import ru.sental.mainmodulespringorm.model.dto.request.CharacterClassRequest;
import ru.sental.mainmodulespringorm.model.dto.response.CharacterClassResponse;
import ru.sental.mainmodulespringorm.model.entity.CharacterClass;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CharacterClassMapper {

    CharacterClass toNewCharacterClass(CharacterClassRequest characterClassRequest);

    CharacterClassResponse toCharacterClassResponse(CharacterClass characterClass);

    List<CharacterClassResponse> toCharacterClassResponseList(List<CharacterClass> characterClassList);
}
