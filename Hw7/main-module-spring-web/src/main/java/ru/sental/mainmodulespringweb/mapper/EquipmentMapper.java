package ru.sental.mainmodulespringweb.mapper;

import org.mapstruct.Mapper;
import ru.sental.mainmodulespringweb.model.dto.request.EquipmentRequest;
import ru.sental.mainmodulespringweb.model.dto.response.EquipmentResponse;
import ru.sental.mainmodulespringweb.model.entity.Equipment;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipmentMapper {

    Equipment toNewEquipment(EquipmentRequest equipmentRequest);

    List<Equipment> toEquipmentList(List<EquipmentRequest> equipmentRequestList);

    EquipmentResponse toEquipmentResponse(Equipment equipment);

    List<EquipmentResponse> toEquipmentResponseList(List<Equipment> equipmentList);
}
