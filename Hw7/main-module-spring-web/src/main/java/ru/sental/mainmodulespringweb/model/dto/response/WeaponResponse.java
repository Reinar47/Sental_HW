package ru.sental.mainmodulespringweb.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import ru.sental.mainmodulespringweb.model.constant.WeaponBonus;
import ru.sental.mainmodulespringweb.model.constant.WeaponDmg;
import ru.sental.mainmodulespringweb.model.constant.WeaponType;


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
