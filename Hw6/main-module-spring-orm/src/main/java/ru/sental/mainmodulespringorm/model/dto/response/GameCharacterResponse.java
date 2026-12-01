package ru.sental.mainmodulespringorm.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.sental.mainmodulespringorm.model.entity.AbilityScores;
import ru.sental.mainmodulespringorm.model.entity.Armor;
import ru.sental.mainmodulespringorm.model.entity.CharacterRace;
import ru.sental.mainmodulespringorm.model.entity.Equipment;
import ru.sental.mainmodulespringorm.model.entity.Inventory;
import ru.sental.mainmodulespringorm.model.entity.UserAccount;
import ru.sental.mainmodulespringorm.model.entity.Weapon;

import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GameCharacterResponse {

    private long characterId;

    private String characterName;

    private int experience;

    private int hitPoints;

    private int maxHitPoints;

    private int level;

    private boolean characterDeleted;

    private AbilityScores abilityScores;

    private Inventory inventory;

    private CharacterRace characterRace;

    private Armor armor;

    private UserAccount userAccount;

    private List<Equipment> equipment;

    private List<Weapon> weapons;

}
