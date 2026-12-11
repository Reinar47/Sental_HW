package ru.sental.mainmodulespringsecurity.service;


import ru.sental.mainmodulespringsecurity.model.dto.request.EquipmentRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.EquipmentResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.EquipmentResponseList;

public interface EquipmentService {

    EquipmentResponse create(EquipmentRequest request);

    EquipmentResponse getById(long id);

    EquipmentResponseList findAll();

    EquipmentResponse update(long id, EquipmentRequest request);

    void delete(long id);
}
