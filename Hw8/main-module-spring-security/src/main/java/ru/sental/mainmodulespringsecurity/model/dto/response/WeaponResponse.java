package ru.sental.mainmodulespringsecurity.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponBonus;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponDmg;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponType;


@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeaponResponse {

    private long weaponId;

    private String weaponName;

    private WeaponDmg weaponDamage;

    private WeaponBonus weaponBonus;

    private WeaponType weaponType;

    private String weaponDescription;

    private Boolean weaponEquipped;

    private int weaponRangeFt;

    private int weaponWeightLbs;
}
