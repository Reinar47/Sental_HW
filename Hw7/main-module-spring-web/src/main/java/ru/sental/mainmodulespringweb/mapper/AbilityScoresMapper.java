package ru.sental.mainmodulespringweb.mapper;

import org.mapstruct.Mapper;
import ru.sental.mainmodulespringweb.annotation.DefaultCharacterAbilityScores;
import ru.sental.mainmodulespringweb.model.dto.request.AbilityScoresRequest;
import ru.sental.mainmodulespringweb.model.dto.response.AbilityScoresResponse;
import ru.sental.mainmodulespringweb.model.entity.AbilityScores;


@Mapper(componentModel = "spring")
public interface AbilityScoresMapper {

    @DefaultCharacterAbilityScores
    AbilityScores defaultAbilityScores (AbilityScoresRequest abilityScoresRequest);

    AbilityScores updateAbilityScores (AbilityScoresRequest abilityScoresRequest);

    AbilityScoresResponse toAbilityScoresResponse(AbilityScores abilityScores);

}
