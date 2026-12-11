package ru.sental.mainmodulespringsecurity.mapper;

import org.mapstruct.Mapper;
import ru.sental.mainmodulespringsecurity.annotation.DefaultCharacterAbilityScores;
import ru.sental.mainmodulespringsecurity.model.dto.request.AbilityScoresRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.AbilityScoresResponse;
import ru.sental.mainmodulespringsecurity.model.entity.AbilityScores;


@Mapper(componentModel = "spring")
public interface AbilityScoresMapper {

    @DefaultCharacterAbilityScores
    AbilityScores defaultAbilityScores (AbilityScoresRequest abilityScoresRequest);

    AbilityScores updateAbilityScores (AbilityScoresRequest abilityScoresRequest);

    AbilityScoresResponse toAbilityScoresResponse(AbilityScores abilityScores);

}
