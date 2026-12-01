package ru.sental.mainmodulespringorm.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.sental.mainmodulespringorm.model.dto.request.WeaponRequest;
import ru.sental.mainmodulespringorm.model.dto.response.WeaponResponse;
import ru.sental.mainmodulespringorm.model.entity.Weapon;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WeaponMapper {

    @Mapping(target = "weaponEquipped", constant = "false")
    Weapon toNewWeapon(WeaponRequest weaponRequest);

    List<Weapon> toWeaponList(List<WeaponRequest> weaponRequestList);

    WeaponResponse toWeaponResponse(Weapon weapon);

    List<WeaponResponse> toWeaponResponseList(List<Weapon> weaponList);
}
