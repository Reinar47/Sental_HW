package ru.sental.mainmodulespringsecurity.model.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class WeaponRequest {

    private String weaponName;

    private String weaponDamage;

    private String weaponBonus;

    private String weaponType;

    private String weaponDescription;

    private Boolean weaponEquipped;

    private int weaponRangeFt;

    private int weaponWeightLbs;
}
