package ru.sental.mainmodulespringweb.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.sental.mainmodulespringweb.model.dto.request.ArmorRequest;
import ru.sental.mainmodulespringweb.model.dto.response.ArmorResponse;
import ru.sental.mainmodulespringweb.model.entity.Armor;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ArmorMapper {

    @Mapping(target = "armorEquipped", constant = "false")
    Armor toNewArmor(ArmorRequest armorRequest);

    ArmorResponse toArmorResponse(Armor armor);

    List<ArmorResponse> toArmorResponseList(List<Armor> armorList);
}
