package ru.sental.mainmodulespringsecurity.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringsecurity.model.constant.MonsterType;
import ru.sental.mainmodulespringsecurity.model.dto.request.MonsterRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.MonsterResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.MonsterResponseList;
import ru.sental.mainmodulespringsecurity.model.entity.Monster;
import ru.sental.mainmodulespringsecurity.mapper.MonsterMapper;
import ru.sental.mainmodulespringsecurity.repository.MonsterRepository;
import ru.sental.mainmodulespringsecurity.service.MonsterService;
import ru.sental.mainmodulespringsecurity.utils.FindAndCheckService;

import java.util.List;


@Service
@RequiredArgsConstructor
public class MonsterServiceImpl implements MonsterService {

    private final MonsterRepository monsterRepository;
    private final MonsterMapper monsterMapper;
    private final FindAndCheckService findAndCheckService;

    @Override
    @Transactional
    public MonsterResponse create(MonsterRequest request) {

        Monster monster = monsterMapper.toNewMonster(request);
        monsterRepository.save(monster);

        return monsterMapper.toMonsterResponse(monster);
    }

    @Override
    public MonsterResponse getById(long id) {

        Monster monster = findAndCheckService.findAndCheckMonster(id);

        return monsterMapper.toMonsterResponse(monster);
    }

    @Override
    public MonsterResponseList findAll() {

        List<Monster> monsters = monsterRepository.findAll();

        List<MonsterResponse> monsterResponseList = monsterMapper.toMonsterResponseList(monsters);

        return new MonsterResponseList(monsterResponseList);
    }

    @Override
    @Transactional
    public MonsterResponse update(long id, MonsterRequest request) {

        Monster existingMonster = findAndCheckService.findAndCheckMonster(id);

        existingMonster.setMonsterName(request.getMonsterName());
        existingMonster.setMonsterType(MonsterType.valueOf(request.getMonsterType().toUpperCase()));
        existingMonster.setMonsterDescription(request.getMonsterDescription());
        existingMonster.setMonsterStrength(request.getMonsterStrength());
        existingMonster.setMonsterDexterity(request.getMonsterDexterity());
        existingMonster.setMonsterConstitution(request.getMonsterConstitution());
        existingMonster.setMonsterIntelligence(request.getMonsterIntelligence());
        existingMonster.setMonsterWisdom(request.getMonsterWisdom());
        existingMonster.setMonsterCharisma(request.getMonsterCharisma());

        monsterRepository.save(existingMonster);

        return monsterMapper.toMonsterResponse(existingMonster);
    }

    @Override
    @Transactional
    public void delete(long id) {

        Monster monster = findAndCheckService.findAndCheckMonster(id);

        monsterRepository.delete(monster.getMonsterId());
    }
}
