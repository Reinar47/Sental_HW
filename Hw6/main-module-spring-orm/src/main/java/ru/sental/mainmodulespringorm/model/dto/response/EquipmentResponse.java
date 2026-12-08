package ru.sental.mainmodulespringorm.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import ru.sental.mainmodulespringorm.model.constant.EquipmentType;


@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquipmentResponse {

    private long equipmentId;

    private String equipmentName;

    private String equipmentDescription;

    private int equipmentAmount;

    private EquipmentType equipmentType;

}
