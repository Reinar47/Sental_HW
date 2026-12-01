package ru.sental.mainmodulespringorm.mapper;

import org.mapstruct.Mapper;
import ru.sental.mainmodulespringorm.annotation.DefaultMonsterAbilityScores;
import ru.sental.mainmodulespringorm.model.dto.request.MonsterRequest;
import ru.sental.mainmodulespringorm.model.dto.response.MonsterResponse;
import ru.sental.mainmodulespringorm.model.entity.Monster;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MonsterMapper {

    @DefaultMonsterAbilityScores
    Monster toNewMonster(MonsterRequest monsterRequest);

    MonsterResponse toMonsterResponse(Monster monster);

    List<MonsterResponse> toMonsterResponseList(List<Monster> monsterList);
}
