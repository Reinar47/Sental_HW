package ru.sental.mainmodulespringweb.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringweb.model.constant.WeaponBonus;
import ru.sental.mainmodulespringweb.model.constant.WeaponDmg;
import ru.sental.mainmodulespringweb.model.constant.WeaponType;
import ru.sental.mainmodulespringweb.model.dto.request.WeaponRequest;
import ru.sental.mainmodulespringweb.model.dto.response.WeaponResponse;
import ru.sental.mainmodulespringweb.model.dto.response.lists.WeaponResponseList;
import ru.sental.mainmodulespringweb.model.entity.Weapon;
import ru.sental.mainmodulespringweb.mapper.WeaponMapper;
import ru.sental.mainmodulespringweb.repository.WeaponRepository;
import ru.sental.mainmodulespringweb.service.WeaponService;
import ru.sental.mainmodulespringweb.utils.FindAndCheckService;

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
