package ru.sental.mainmodulespringsecurity.model.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MonsterRequest {

    private String monsterName;

    private String monsterType;

    private String monsterDescription;

    private int monsterStrength;

    private int monsterDexterity;

    private int monsterConstitution;

    private int monsterIntelligence;

    private int monsterWisdom;

    private int monsterCharisma;

    private boolean monsterDeleted;
}
