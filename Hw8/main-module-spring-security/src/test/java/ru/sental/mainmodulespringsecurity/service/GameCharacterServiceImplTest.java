package ru.sental.mainmodulespringsecurity.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.annotation.Description;
import ru.sental.mainmodulespringsecurity.mapper.AbilityScoresMapper;
import ru.sental.mainmodulespringsecurity.mapper.ArmorMapper;
import ru.sental.mainmodulespringsecurity.mapper.CharacterClassMapper;
import ru.sental.mainmodulespringsecurity.mapper.CharacterRaceMapper;
import ru.sental.mainmodulespringsecurity.mapper.EquipmentMapper;
import ru.sental.mainmodulespringsecurity.mapper.GameCharacterMapper;
import ru.sental.mainmodulespringsecurity.mapper.WeaponMapper;
import ru.sental.mainmodulespringsecurity.model.dto.request.GameCharacterRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.GameCharacterResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.GameCharacterResponseList;
import ru.sental.mainmodulespringsecurity.model.entity.AbilityScores;
import ru.sental.mainmodulespringsecurity.model.entity.Armor;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterClass;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterRace;
import ru.sental.mainmodulespringsecurity.model.entity.Equipment;
import ru.sental.mainmodulespringsecurity.model.entity.GameCharacter;
import ru.sental.mainmodulespringsecurity.model.entity.Weapon;
import ru.sental.mainmodulespringsecurity.repository.ArmorRepository;
import ru.sental.mainmodulespringsecurity.repository.CharacterClassRepository;
import ru.sental.mainmodulespringsecurity.repository.CharacterRaceRepository;
import ru.sental.mainmodulespringsecurity.repository.GameCharacterRepository;
import ru.sental.mainmodulespringsecurity.service.impl.GameCharacterServiceImpl;
import ru.sental.mainmodulespringsecurity.testEntityes.EntityGeneratorTest;
import ru.sental.mainmodulespringsecurity.utils.FindAndCheckService;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GameCharacterServiceImplTest {

    @Mock
    private GameCharacterRepository gameCharacterRepository;
    @Mock
    private GameCharacterMapper gameCharacterMapper;
    @Mock
    private AbilityScoresMapper abilityScoresMapper;
    @Mock
    private CharacterRaceRepository characterRaceRepository;
    @Mock
    private CharacterClassRepository characterClassRepository;
    @Mock
    private ArmorRepository armorRepository;
    @Mock
    private CharacterRaceMapper characterRaceMapper;
    @Mock
    private CharacterClassMapper characterClassMapper;
    @Mock
    private ArmorMapper armorMapper;
    @Mock
    private EquipmentMapper equipmentMapper;
    @Mock
    private WeaponMapper weaponMapper;
    @Mock
    private FindAndCheckService findAndCheckService;

    @InjectMocks
    private GameCharacterServiceImpl gameCharacterService;

    private GameCharacter testGameCharacter;
    private GameCharacterRequest gameCharacterRequest;
    private AbilityScores abilityScores;
    private CharacterRace characterRace;
    private CharacterClass characterClass;
    private Armor armor;
    private Weapon weapon;
    private GameCharacterResponse gameCharacterResponse;
    private Equipment equipment;


    @BeforeEach
    void setup() {
        EntityGeneratorTest entityGeneratorTest = new EntityGeneratorTest();

        testGameCharacter = entityGeneratorTest.getGameCharacter();
        gameCharacterRequest = entityGeneratorTest.getGameCharacterRequest();
        abilityScores = entityGeneratorTest.getAbilityScores();
        characterRace = entityGeneratorTest.getRace();
        characterClass = entityGeneratorTest.getCharacterClass();
        armor = entityGeneratorTest.getArmor();
        weapon = entityGeneratorTest.getWeapon();
        gameCharacterResponse = entityGeneratorTest.getGameCharacterResponse();
        equipment = entityGeneratorTest.getEquipment();

    }

    @Test
    @DisplayName("Создание персонажа")
    @Description("Проверяет, что при создании игрового персонажа правильно устанавливаются зависимости и возвращается GameCharacterResponse")
    void createGameCharacter_setsDependenciesAndReturnsResponse() {
        GameCharacterRequest request = gameCharacterRequest;
        GameCharacter gameCharacter = testGameCharacter;
        gameCharacter.setCharacterId(1L);

        AbilityScores ability = abilityScores;
        CharacterRace race = characterRace;

        CharacterClass charClass = characterClass;
        Armor charArmor = armor;
        GameCharacterResponse response = gameCharacterResponse;
        response.setCharacterId(1L);

        when(gameCharacterMapper.toNewGameCharacter(request)).thenReturn(gameCharacter);
        when(abilityScoresMapper.defaultAbilityScores(request.getAbilityScoresRequest())).thenReturn(ability);
        when(characterRaceRepository.findById(1L)).thenReturn(Optional.of(race));
        when(characterClassRepository.findById(1L)).thenReturn(Optional.of(charClass));
        when(armorRepository.findById(1L)).thenReturn(Optional.of(charArmor));
        when(gameCharacterMapper.toGameCharacterResponse(gameCharacter)).thenReturn(response);

        GameCharacterResponse result = gameCharacterService.createGameCharacter(request);

        assertThat(result.getCharacterId()).isEqualTo(1L);
        verify(gameCharacterMapper).toNewGameCharacter(request);
        verify(abilityScoresMapper).defaultAbilityScores(request.getAbilityScoresRequest());
        verify(characterRaceRepository).findById(1L);
        verify(characterClassRepository).findById(1L);
        verify(armorRepository).findById(1L);
        verify(gameCharacterMapper).toGameCharacterResponse(gameCharacter);

    }

    @Test
    @DisplayName("Поиск персонажа и брони по ID")
    @Description("Проверяет, что при наличии персонажа в базе возвращается GameCharacterResponse с бронёй")
    void findGameCharacterAndArmorById_checksExistsAndMaps() {
        GameCharacter entity = testGameCharacter;
        entity.setCharacterId(2L);
        GameCharacterResponse response = gameCharacterResponse;
        response.setCharacterId(2L);

        when(gameCharacterRepository.findGameCharacterAndArmorById(2L)).thenReturn(entity);
        when(gameCharacterMapper.toGameCharacterResponse(entity)).thenReturn(response);

        GameCharacterResponse result = gameCharacterService.findGameCharacterAndArmorById(2L);

        assertThat(result.getCharacterId()).isEqualTo(2L);
        verify(findAndCheckService).findAndCheckGameCharacter(2L);
        verify(gameCharacterRepository).findGameCharacterAndArmorById(2L);
        verify(gameCharacterMapper).toGameCharacterResponse(entity);
    }


    @Test
    @DisplayName("Получение персонажа по ID")
    @Description("Проверяет, что при наличии персонажа в базе возвращается GameCharacterResponse")
    void gameCharacterGetById_checksExistsAndMaps() {
        GameCharacter entity = testGameCharacter;
        entity.setCharacterId(3L);
        GameCharacterResponse response = gameCharacterResponse;
        response.setCharacterId(3L);

        when(gameCharacterRepository.findById(3L)).thenReturn(Optional.of(entity));
        when(gameCharacterMapper.toGameCharacterResponse(entity)).thenReturn(response);

        GameCharacterResponse result = gameCharacterService.gameCharacterGetById(3L);

        assertThat(result.getCharacterId()).isEqualTo(3L);
        verify(findAndCheckService).findAndCheckGameCharacter(3L);
        verify(gameCharacterRepository).findById(3L);
        verify(gameCharacterMapper).toGameCharacterResponse(entity);
    }


    @Test
    @DisplayName("Получение списка всех персонажей")
    @Description("Проверяет, что метод findAll репозитория вызывается и список сущностей мапится в GameCharacterResponseList")
    void findAllGameCharacters_callsRepositoryAndMaps() {
        List<GameCharacter> entities = List.of(testGameCharacter);
        GameCharacterResponse response = gameCharacterResponse;
        response.setCharacterId(1L);
        List<GameCharacterResponse> responses = List.of(response);

        when(gameCharacterRepository.findAll()).thenReturn(entities);
        when(gameCharacterMapper.toGameCharacterResponseList(entities)).thenReturn(responses);

        GameCharacterResponseList result = gameCharacterService.findAllGameCharacters();

        assertThat(result).isNotNull();
        verify(gameCharacterRepository).findAll();
        verify(gameCharacterMapper).toGameCharacterResponseList(entities);
    }


    @Test
    @DisplayName("Обновление данных персонажа")
    @Description("Проверяет, что все поля персонажа обновляются и сохраняются в базе данных")
    void updateGameCharacter_setsAllFieldsAndSaves() {
        GameCharacterRequest request = gameCharacterRequest;

        GameCharacter existing = testGameCharacter;
        existing.setCharacterId(4L);

        AbilityScores ability = abilityScores;
        CharacterRace race = characterRace;
        CharacterClass clazz = characterClass;
        Armor charArmor = armor;
        List<Equipment> equipmentList = List.of(equipment);
        List<Weapon> weaponList = List.of(weapon);

        GameCharacterResponse response = gameCharacterResponse;
        response.setCharacterId(4L);

        when(findAndCheckService.findAndCheckGameCharacter(4L)).thenReturn(existing);
        when(gameCharacterRepository.findById(4L)).thenReturn(Optional.of(existing));
        when(abilityScoresMapper.updateAbilityScores(request.getAbilityScoresRequest())).thenReturn(ability);
        when(characterRaceMapper.toNewCharacterRace(request.getCharacterRaceRequest())).thenReturn(race);
        when(characterClassMapper.toNewCharacterClass(request.getCharacterClassRequest())).thenReturn(clazz);
        when(armorMapper.toNewArmor(request.getArmorRequest())).thenReturn(charArmor);
        when(equipmentMapper.toEquipmentList(request.getEquipmentRequestList())).thenReturn(equipmentList);
        when(weaponMapper.toWeaponList(request.getWeaponRequestList())).thenReturn(weaponList);
        when(gameCharacterRepository.save(existing)).thenReturn(existing);
        when(gameCharacterMapper.toGameCharacterResponse(existing)).thenReturn(response);

        GameCharacterResponse result = gameCharacterService.updateGameCharacter(4L, request);

        assertThat(result.getCharacterId()).isEqualTo(4L);
        verify(findAndCheckService).findAndCheckGameCharacter(4L);
        verify(gameCharacterRepository).findById(4L);
        verify(abilityScoresMapper).updateAbilityScores(request.getAbilityScoresRequest());
        verify(characterRaceMapper).toNewCharacterRace(request.getCharacterRaceRequest());
        verify(characterClassMapper).toNewCharacterClass(request.getCharacterClassRequest());
        verify(armorMapper).toNewArmor(request.getArmorRequest());
        verify(equipmentMapper).toEquipmentList(request.getEquipmentRequestList());
        verify(weaponMapper).toWeaponList(request.getWeaponRequestList());
        verify(gameCharacterRepository).save(existing);
        verify(gameCharacterMapper).toGameCharacterResponse(existing);
    }


    @Test
    @DisplayName("Удаление персонажа по ID")
    @Description("Проверяет, что метод findAndCheckService вызывается и персонаж удаляется из репозитория")
    void deleteGameCharacter_checksExistsAndDeletes() {
        GameCharacter entity = testGameCharacter;
        entity.setCharacterId(5L);

        when(findAndCheckService.findAndCheckGameCharacter(5L)).thenReturn(entity);

        gameCharacterService.deleteGameCharacter(5L);

        verify(findAndCheckService).findAndCheckGameCharacter(5L);
        verify(gameCharacterRepository).delete(5L);
    }
}