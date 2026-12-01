package ru.sental.mainmodulespringorm.mapper;

import org.mapstruct.Mapper;
import ru.sental.mainmodulespringorm.annotation.DefaultCharacterAbilityScores;
import ru.sental.mainmodulespringorm.model.dto.request.AbilityScoresRequest;
import ru.sental.mainmodulespringorm.model.dto.response.AbilityScoresResponse;
import ru.sental.mainmodulespringorm.model.entity.AbilityScores;


@Mapper(componentModel = "spring")
public interface AbilityScoresMapper {

    @DefaultCharacterAbilityScores
    AbilityScores defaultAbilityScores (AbilityScoresRequest abilityScoresRequest);

    AbilityScores updateAbilityScores (AbilityScoresRequest abilityScoresRequest);

    AbilityScoresResponse toAbilityScoresResponse(AbilityScores abilityScores);

}
