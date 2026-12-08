package ru.sental.mainmodulespringweb.model.dto.response.shortResponses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import ru.sental.mainmodulespringweb.model.constant.MonsterType;


@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MonsterShortResponse {

    private long monsterId;

    private String monsterName;

    private MonsterType monsterType;


}
