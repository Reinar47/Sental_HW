package ru.sental.mainmodulespringweb.service;


import ru.sental.mainmodulespringweb.model.dto.request.EquipmentRequest;
import ru.sental.mainmodulespringweb.model.dto.response.EquipmentResponse;
import ru.sental.mainmodulespringweb.model.dto.response.lists.EquipmentResponseList;

public interface EquipmentService {

    EquipmentResponse create(EquipmentRequest request);

    EquipmentResponse getById(long id);

    EquipmentResponseList findAll();

    EquipmentResponse update(long id, EquipmentRequest request);

    void delete(long id);
}
