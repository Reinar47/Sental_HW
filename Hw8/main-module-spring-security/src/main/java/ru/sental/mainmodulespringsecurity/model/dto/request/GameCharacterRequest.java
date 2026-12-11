package ru.sental.mainmodulespringsecurity.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GameCharacterRequest {

    private String characterName;

    private int experience;

    private int hitPoints;

    private int maxHitPoints;

    private int level;

    private boolean characterDeleted;

    private AbilityScoresRequest abilityScoresRequest;

    private CharacterRaceRequest characterRaceRequest;

    private CharacterClassRequest characterClassRequest;

    private ArmorRequest armorRequest;

    private List<EquipmentRequest> equipmentRequestList = new ArrayList<>();

    private List<WeaponRequest> weaponRequestList = new ArrayList<>();

}
