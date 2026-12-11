package ru.sental.mainmodulespringsecurity.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringsecurity.model.dto.request.GameCharacterRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.GameCharacterResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.GameCharacterResponseList;
import ru.sental.mainmodulespringsecurity.model.entity.GameCharacter;
import ru.sental.mainmodulespringsecurity.mapper.AbilityScoresMapper;
import ru.sental.mainmodulespringsecurity.mapper.ArmorMapper;
import ru.sental.mainmodulespringsecurity.mapper.CharacterClassMapper;
import ru.sental.mainmodulespringsecurity.mapper.CharacterRaceMapper;
import ru.sental.mainmodulespringsecurity.mapper.EquipmentMapper;
import ru.sental.mainmodulespringsecurity.mapper.GameCharacterMapper;
import ru.sental.mainmodulespringsecurity.mapper.WeaponMapper;
import ru.sental.mainmodulespringsecurity.repository.ArmorRepository;
import ru.sental.mainmodulespringsecurity.repository.CharacterClassRepository;
import ru.sental.mainmodulespringsecurity.repository.CharacterRaceRepository;
import ru.sental.mainmodulespringsecurity.repository.GameCharacterRepository;
import ru.sental.mainmodulespringsecurity.service.GameCharacterService;
import ru.sental.mainmodulespringsecurity.utils.FindAndCheckService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GameCharacterServiceImpl implements GameCharacterService {

    private final GameCharacterRepository gameCharacterRepository;
    private final GameCharacterMapper gameCharacterMapper;
    private final AbilityScoresMapper abilityScoresMapper;
    private final CharacterRaceRepository characterRaceRepository;
    private final CharacterClassRepository characterClassRepository;
    private final ArmorRepository armorRepository;
    private final CharacterRaceMapper characterRaceMapper;
    private final CharacterClassMapper characterClassMapper;
    private final ArmorMapper armorMapper;
    private final EquipmentMapper equipmentMapper;
    private final WeaponMapper weaponMapper;
    private final FindAndCheckService findAndCheckService;

    /**
     * Первая запись в БД CharacterRace, CharacterClass, Armor это заглушка с ID = 1 (Что бы не было null)
     */
    private static final long DEFAULT_DUMMY_ID = 1L;

    @Override
    @Transactional
    public GameCharacterResponse createGameCharacter(GameCharacterRequest gameCharacterRequest) {

        GameCharacter gameCharacter = gameCharacterMapper.toNewGameCharacter(gameCharacterRequest);
        gameCharacter.setAbilityScores(
                abilityScoresMapper.defaultAbilityScores(gameCharacterRequest.getAbilityScoresRequest()));
        gameCharacter.setCharacterRace(characterRaceRepository.findById(DEFAULT_DUMMY_ID).get());
        gameCharacter.setCharacterClass(characterClassRepository.findById(DEFAULT_DUMMY_ID).get());
        gameCharacter.setArmor(armorRepository.findById(DEFAULT_DUMMY_ID).get());
        gameCharacter.setEquipment(new ArrayList<>());
        gameCharacter.setWeapons(new ArrayList<>());

        gameCharacterRepository.save(gameCharacter);

        return gameCharacterMapper.toGameCharacterResponse(gameCharacter);

    }

    @Override
    public GameCharacterResponse findGameCharacterAndArmorById(long characterId){

        findAndCheckService.findAndCheckGameCharacter(characterId);

        return gameCharacterMapper
                .toGameCharacterResponse(gameCharacterRepository.findGameCharacterAndArmorById(characterId));
    }

    @Override
    public GameCharacterResponse gameCharacterGetById(long characterId) {
        findAndCheckService.findAndCheckGameCharacter(characterId);

        return gameCharacterMapper
                .toGameCharacterResponse(gameCharacterRepository.findById(characterId).get());
    }

    @Override
    public GameCharacterResponseList findAllGameCharacters() {

        List<GameCharacter> gameCharacters = gameCharacterRepository.findAll();
        List<GameCharacterResponse> gameCharacterResponseList =
                gameCharacterMapper.toGameCharacterResponseList(gameCharacters);

        return new GameCharacterResponseList(gameCharacterResponseList);
    }

    @Override
    @Transactional
    public GameCharacterResponse updateGameCharacter(long characterId, GameCharacterRequest request) {

        findAndCheckService.findAndCheckGameCharacter(characterId);

        GameCharacter existChar = gameCharacterRepository.findById(characterId).get();

        existChar.setCharacterName(request.getCharacterName());
        existChar.setExperience(request.getExperience());
        existChar.setHitPoints(request.getHitPoints());
        existChar.setMaxHitPoints(request.getMaxHitPoints());
        existChar.setLevel(request.getLevel());
        existChar.setCharacterDeleted(request.isCharacterDeleted());
        existChar.setAbilityScores(abilityScoresMapper.updateAbilityScores(request.getAbilityScoresRequest()));
        existChar.setCharacterRace(characterRaceMapper.toNewCharacterRace(request.getCharacterRaceRequest()));
        existChar.setCharacterClass(characterClassMapper.toNewCharacterClass(request.getCharacterClassRequest()));
        existChar.setArmor(armorMapper.toNewArmor(request.getArmorRequest()));
        existChar.setEquipment(equipmentMapper.toEquipmentList(request.getEquipmentRequestList()));
        existChar.setWeapons(weaponMapper.toWeaponList(request.getWeaponRequestList()));

        gameCharacterRepository.save(existChar);

        return gameCharacterMapper.toGameCharacterResponse(existChar);

    }

    @Override
    @Transactional
    public void deleteGameCharacter(long characterId) {

        findAndCheckService.findAndCheckGameCharacter(characterId);

        gameCharacterRepository.delete(characterId);
    }
}
