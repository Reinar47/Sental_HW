package ru.sental.mainmodulespringweb.utils.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.sental.mainmodulespringweb.exception.ResourceNotFoundException;
import ru.sental.mainmodulespringweb.model.entity.Armor;
import ru.sental.mainmodulespringweb.model.entity.CharacterClass;
import ru.sental.mainmodulespringweb.model.entity.CharacterRace;
import ru.sental.mainmodulespringweb.model.entity.Equipment;
import ru.sental.mainmodulespringweb.model.entity.GameCharacter;
import ru.sental.mainmodulespringweb.model.entity.Monster;
import ru.sental.mainmodulespringweb.model.entity.UserAccount;
import ru.sental.mainmodulespringweb.model.entity.Weapon;
import ru.sental.mainmodulespringweb.repository.ArmorRepository;
import ru.sental.mainmodulespringweb.repository.CharacterClassRepository;
import ru.sental.mainmodulespringweb.repository.CharacterRaceRepository;
import ru.sental.mainmodulespringweb.repository.EquipmentRepository;
import ru.sental.mainmodulespringweb.repository.GameCharacterRepository;
import ru.sental.mainmodulespringweb.repository.MonsterRepository;
import ru.sental.mainmodulespringweb.repository.UserAccountRepository;
import ru.sental.mainmodulespringweb.repository.WeaponRepository;
import ru.sental.mainmodulespringweb.utils.FindAndCheckService;

import static ru.sental.mainmodulespringweb.utils.messages.ExceptionMessages.ENTITY_NOT_FOUND;

@Component
@RequiredArgsConstructor
public class FindAndCheckServiceImpl implements FindAndCheckService {

    private final UserAccountRepository userAccountRepository;
    private final GameCharacterRepository gameCharacterRepository;
    private final ArmorRepository armorRepository;
    private final CharacterClassRepository characterClassRepository;
    private final CharacterRaceRepository characterRaceRepository;
    private final EquipmentRepository equipmentRepository;
    private final MonsterRepository monsterRepository;
    private final WeaponRepository weaponRepository;


    @Override
    public UserAccount findAndCheckUser(long userId) {

        UserAccount userAccount = userAccountRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User" + ENTITY_NOT_FOUND + "id: " + userId));

        return userAccount;
    }

    @Override
    public UserAccount findAndCheckUser(String email) {

        UserAccount userAccount = userAccountRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User" + ENTITY_NOT_FOUND + "email: " + email));

        return userAccount;
    }

    @Override
    public GameCharacter findAndCheckGameCharacter(long characterId) {

        GameCharacter gameCharacter = gameCharacterRepository.findById(characterId)
                .orElseThrow(() -> new ResourceNotFoundException("GameCharacter" + ENTITY_NOT_FOUND + "id: " + characterId));

        return gameCharacter;
    }

    @Override
    public Armor findAndCheckArmor(long armorId) {

        Armor armor = armorRepository.findById(armorId)
                .orElseThrow(() -> new ResourceNotFoundException("Armor" + ENTITY_NOT_FOUND + "id: " + armorId));

        return armor;
    }

    @Override
    public CharacterClass findAndCheckCharacterClass(long classId) {

        CharacterClass characterClass = characterClassRepository.findById(classId)
                .orElseThrow(() -> new ResourceNotFoundException("CharacterClass" + ENTITY_NOT_FOUND + "id: " + classId));

        return characterClass;
    }

    @Override
    public CharacterRace findAndCheckCharacterRace(long raceId) {

        CharacterRace characterRace = characterRaceRepository.findById(raceId)
                .orElseThrow(() -> new ResourceNotFoundException("CharacterRace" + ENTITY_NOT_FOUND + "id: " + raceId));

        return characterRace;
    }

    @Override
    public Equipment findAndCheckEquipment(long equipmentId) {

        Equipment equipment = equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment not found with id: " + equipmentId));

        return equipment;
    }

    @Override
    public Monster findAndCheckMonster(long monsterId) {

        Monster monster = monsterRepository.findById(monsterId)
                .orElseThrow(() -> new ResourceNotFoundException("Monster not found with id: " + monsterId));

        return monster;
    }

    @Override
    public Weapon findAndCheckWeapon(long weaponId) {

        Weapon weapon = weaponRepository.findById(weaponId)
                .orElseThrow(() -> new ResourceNotFoundException("Weapon not found with id: " + weaponId));

        return weapon;
    }

}
