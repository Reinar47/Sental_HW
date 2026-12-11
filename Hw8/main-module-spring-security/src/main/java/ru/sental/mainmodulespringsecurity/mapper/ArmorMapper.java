package ru.sental.mainmodulespringsecurity.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.sental.mainmodulespringsecurity.model.dto.request.ArmorRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.ArmorResponse;
import ru.sental.mainmodulespringsecurity.model.entity.Armor;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ArmorMapper {

    @Mapping(target = "armorEquipped", constant = "false")
    Armor toNewArmor(ArmorRequest armorRequest);

    ArmorResponse toArmorResponse(Armor armor);

    List<ArmorResponse> toArmorResponseList(List<Armor> armorList);
}
