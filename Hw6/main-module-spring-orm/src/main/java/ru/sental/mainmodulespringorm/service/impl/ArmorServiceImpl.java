package ru.sental.mainmodulespringorm.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringorm.exception.ResourceNotFoundException;
import ru.sental.mainmodulespringorm.model.constant.ArmorClass;
import ru.sental.mainmodulespringorm.model.dto.request.ArmorRequest;
import ru.sental.mainmodulespringorm.model.dto.response.ArmorResponse;
import ru.sental.mainmodulespringorm.model.dto.response.lists.ArmorResponseList;
import ru.sental.mainmodulespringorm.model.entity.Armor;
import ru.sental.mainmodulespringorm.mapper.ArmorMapper;
import ru.sental.mainmodulespringorm.repository.ArmorRepository;
import ru.sental.mainmodulespringorm.service.ArmorService;
import ru.sental.mainmodulespringorm.utils.FindAndCheckService;

import java.util.List;

import static ru.sental.mainmodulespringorm.utils.messages.ExceptionMessages.ENTITY_NOT_FOUND;


@Service
@RequiredArgsConstructor
public class ArmorServiceImpl implements ArmorService {

    private final ArmorRepository armorRepository;
    private final ArmorMapper armorMapper;
    private final FindAndCheckService findAndCheckService;

    @Override
    @Transactional
    public ArmorResponse create(ArmorRequest request) {

        Armor armor = armorMapper.toNewArmor(request);
        armorRepository.save(armor);

        return armorMapper.toArmorResponse(armor);
    }

    @Override
    public ArmorResponse findByIdWithCharacters(long armorId){

        if (!armorRepository.existsById(armorId)){
            throw new ResourceNotFoundException("Armor" + ENTITY_NOT_FOUND + "armorId: " + armorId);
        }

        return armorMapper.toArmorResponse(armorRepository.findByIdWithCharacters(armorId));
    }

    @Override
    public ArmorResponse getById(long id) {
        Armor armor = findAndCheckService.findAndCheckArmor(id);

        return armorMapper.toArmorResponse(armor);
    }

    @Override
    public ArmorResponseList findAll() {

        List<Armor> armors = armorRepository.findAll();

        List<ArmorResponse> armorResponseList = armorMapper.toArmorResponseList(armors);

        return new ArmorResponseList(armorResponseList);
    }

    @Override
    @Transactional
    public ArmorResponse update(long id, ArmorRequest request) {

        Armor existingArmor = findAndCheckService.findAndCheckArmor(id);

        existingArmor.setArmorName(request.getArmorName());
        existingArmor.setArmorClass(ArmorClass.valueOf(request.getArmorClass().toUpperCase()));
        existingArmor.setArmorWeightLbs(request.getArmorWeightLbs());
        existingArmor.setArmorDescription(request.getArmorDescription());

        armorRepository.save(existingArmor);

        return armorMapper.toArmorResponse(existingArmor);
    }

    @Override
    @Transactional
    public void delete(long id) {
        Armor existingArmor = findAndCheckService.findAndCheckArmor(id);
        armorRepository.delete(existingArmor.getArmorId());
    }
}
