package ru.sental.mainmodulespringsecurity.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import ru.sental.mainmodulespringsecurity.model.constant.MonsterType;


@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MonsterResponse {

    private long monsterId;

    private String monsterName;

    private MonsterType monsterType;

    private String monsterDescription;

    private int monsterStrength;

    private int monsterDexterity;

    private int monsterConstitution;

    private int monsterIntelligence;

    private int monsterWisdom;

    private int monsterCharisma;

    private boolean monsterDeleted;

}
