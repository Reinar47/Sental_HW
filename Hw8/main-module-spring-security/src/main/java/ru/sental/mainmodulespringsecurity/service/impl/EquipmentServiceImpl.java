package ru.sental.mainmodulespringsecurity.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringsecurity.model.dto.request.EquipmentRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.EquipmentResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.EquipmentResponseList;
import ru.sental.mainmodulespringsecurity.model.entity.Equipment;
import ru.sental.mainmodulespringsecurity.mapper.EquipmentMapper;
import ru.sental.mainmodulespringsecurity.repository.EquipmentRepository;
import ru.sental.mainmodulespringsecurity.service.EquipmentService;
import ru.sental.mainmodulespringsecurity.utils.FindAndCheckService;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EquipmentServiceImpl implements EquipmentService {

    private final EquipmentRepository equipmentRepository;
    private final EquipmentMapper equipmentMapper;
    private final FindAndCheckService findAndCheckService;

    @Override
    @Transactional
    public EquipmentResponse create(EquipmentRequest request) {

        Equipment equipment = equipmentMapper.toNewEquipment(request);
        equipmentRepository.save(equipment);

        return equipmentMapper.toEquipmentResponse(equipment);
    }

    @Override
    public EquipmentResponse getById(long id) {

        Equipment equipment = findAndCheckService.findAndCheckEquipment(id);

        return equipmentMapper.toEquipmentResponse(equipment);
    }

    @Override
    public EquipmentResponseList findAll() {

        List<Equipment> equipments = equipmentRepository.findAll();

        List<EquipmentResponse> equipmentResponseList = equipmentMapper.toEquipmentResponseList(equipments);

        return new EquipmentResponseList(equipmentResponseList);
    }

    @Override
    @Transactional
    public EquipmentResponse update(long id, EquipmentRequest request) {

        Equipment existingEquipment = findAndCheckService.findAndCheckEquipment(id);

        existingEquipment.setEquipmentName(request.getEquipmentName());
        existingEquipment.setEquipmentDescription(request.getEquipmentDescription());
        existingEquipment.setEquipmentAmount(request.getEquipmentAmount());
        existingEquipment.setEquipmentType(request.getEquipmentType());

        equipmentRepository.save(existingEquipment);

        return equipmentMapper.toEquipmentResponse(existingEquipment);
    }

    @Override
    @Transactional
    public void delete(long id) {

        Equipment equipment = findAndCheckService.findAndCheckEquipment(id);

        equipmentRepository.delete(equipment.getEquipmentId());
    }
}
