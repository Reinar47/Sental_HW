package ru.sental.mainmodulespringorm.model.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.sental.mainmodulespringorm.model.constant.EquipmentType;


@Getter
@Setter
@NoArgsConstructor
public class EquipmentRequest {

    private String equipmentName;

    private String equipmentDescription;

    private int equipmentAmount;

    private EquipmentType equipmentType;
}
