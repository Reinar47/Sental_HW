package ru.sental.mainmodulespringorm.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.sental.mainmodulespringorm.model.constant.EquipmentType;
import ru.sental.mainmodulespringorm.model.entity.GameCharacter;

import java.util.List;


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
