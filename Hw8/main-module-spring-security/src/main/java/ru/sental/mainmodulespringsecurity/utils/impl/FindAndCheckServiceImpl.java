package ru.sental.mainmodulespringsecurity.utils.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.sental.mainmodulespringsecurity.exception.ResourceNotFoundException;
import ru.sental.mainmodulespringsecurity.model.entity.Armor;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterClass;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterRace;
import ru.sental.mainmodulespringsecurity.model.entity.Equipment;
import ru.sental.mainmodulespringsecurity.model.entity.GameCharacter;
import ru.sental.mainmodulespringsecurity.model.entity.Monster;
import ru.sental.mainmodulespringsecurity.model.entity.UserAccount;
import ru.sental.mainmodulespringsecurity.model.entity.Weapon;
import ru.sental.mainmodulespringsecurity.repository.ArmorRepository;
import ru.sental.mainmodulespringsecurity.repository.CharacterClassRepository;
import ru.sental.mainmodulespringsecurity.repository.CharacterRaceRepository;
import ru.sental.mainmodulespringsecurity.repository.EquipmentRepository;
import ru.sental.mainmodulespringsecurity.repository.GameCharacterRepository;
import ru.sental.mainmodulespringsecurity.repository.MonsterRepository;
import ru.sental.mainmodulespringsecurity.repository.UserAccountRepository;
import ru.sental.mainmodulespringsecurity.repository.WeaponRepository;
import ru.sental.mainmodulespringsecurity.utils.FindAndCheckService;

import static ru.sental.mainmodulespringsecurity.utils.messages.ExceptionMessages.ENTITY_NOT_FOUND;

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
