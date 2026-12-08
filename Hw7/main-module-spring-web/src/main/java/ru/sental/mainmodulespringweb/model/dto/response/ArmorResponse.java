package ru.sental.mainmodulespringweb.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.sental.mainmodulespringweb.model.constant.ArmorClass;
import ru.sental.mainmodulespringweb.model.entity.GameCharacter;

import java.util.List;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArmorResponse {

    private long armorId;

    private String armorName;

    private ArmorClass armorClass;

    private int armorWeightLbs;

    private String armorDescription;

    private Boolean armorEquipped;

    List<GameCharacter> gameCharacter;

}
