package ru.sental.mainmodulespringsecurity.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponBonus;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponDmg;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponType;
import ru.sental.mainmodulespringsecurity.model.dto.request.WeaponRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.WeaponResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.WeaponResponseList;
import ru.sental.mainmodulespringsecurity.model.entity.Weapon;
import ru.sental.mainmodulespringsecurity.mapper.WeaponMapper;
import ru.sental.mainmodulespringsecurity.repository.WeaponRepository;
import ru.sental.mainmodulespringsecurity.service.WeaponService;
import ru.sental.mainmodulespringsecurity.utils.FindAndCheckService;

import java.util.List;


@Service
@RequiredArgsConstructor
public class WeaponServiceImpl implements WeaponService {

    private final WeaponRepository weaponRepository;
    private final WeaponMapper weaponMapper;
    private final FindAndCheckService findAndCheckService;

    @Override
    @Transactional
    public WeaponResponse create(WeaponRequest request) {

        Weapon weapon = weaponMapper.toNewWeapon(request);
        weaponRepository.save(weapon);

        return weaponMapper.toWeaponResponse(weapon);
    }

    @Override
    public WeaponResponse getById(long id) {

        Weapon weapon = findAndCheckService.findAndCheckWeapon(id);

        return weaponMapper.toWeaponResponse(weapon);
    }

    @Override
    public WeaponResponseList findAll() {

        List<Weapon> weapons = weaponRepository.findAll();

        List<WeaponResponse> weaponResponseList = weaponMapper.toWeaponResponseList(weapons);

        return new WeaponResponseList(weaponResponseList);
    }

    @Override
    @Transactional
    public WeaponResponse update(long id, WeaponRequest request) {

        Weapon existingWeapon = findAndCheckService.findAndCheckWeapon(id);

        existingWeapon.setWeaponName(request.getWeaponName());
        existingWeapon.setWeaponDamage(WeaponDmg.valueOf(request.getWeaponDamage().toUpperCase()));
        existingWeapon.setWeaponBonus(WeaponBonus.valueOf(request.getWeaponBonus().toUpperCase()));
        existingWeapon.setWeaponType(WeaponType.valueOf(request.getWeaponType().toLowerCase()));
        existingWeapon.setWeaponDescription(request.getWeaponDescription());
        existingWeapon.setWeaponRangeFt(request.getWeaponRangeFt());
        existingWeapon.setWeaponWeightLbs(request.getWeaponWeightLbs());

        weaponRepository.save(existingWeapon);

        return weaponMapper.toWeaponResponse(existingWeapon);
    }

    @Override
    @Transactional
    public void delete(long id) {

        Weapon weapon = findAndCheckService.findAndCheckWeapon(id);

        weaponRepository.delete(weapon.getWeaponId());
    }
}
