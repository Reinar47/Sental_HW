package ru.sental.mainmodulespringorm.model.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ArmorRequest {

    private String armorName;

    private String armorClass;

    private int armorWeightLbs;

    private String armorDescription;

    private Boolean armorEquipped;
}
