package ru.sental.mainmodulespringweb.mapper;

import org.mapstruct.Mapper;
import ru.sental.mainmodulespringweb.annotation.DefaultMonsterAbilityScores;
import ru.sental.mainmodulespringweb.model.dto.request.MonsterRequest;
import ru.sental.mainmodulespringweb.model.dto.response.MonsterResponse;
import ru.sental.mainmodulespringweb.model.dto.response.shortResponses.MonsterShortResponse;
import ru.sental.mainmodulespringweb.model.entity.Monster;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MonsterMapper {

    @DefaultMonsterAbilityScores
    Monster toNewMonster(MonsterRequest monsterRequest);

    MonsterResponse toMonsterResponse(Monster monster);

    MonsterShortResponse toMonsterShortResponse(Monster monster);

    List<MonsterShortResponse> toMonsterShortResponseList(List<Monster> monster);

    List<MonsterResponse> toMonsterResponseList(List<Monster> monsterList);
}
