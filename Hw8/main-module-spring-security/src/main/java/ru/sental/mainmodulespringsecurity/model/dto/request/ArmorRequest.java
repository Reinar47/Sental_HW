package ru.sental.mainmodulespringsecurity.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArmorRequest {

    private String armorName;

    private String armorClass;

    private int armorWeightLbs;

    private String armorDescription;

    private Boolean armorEquipped;
}
