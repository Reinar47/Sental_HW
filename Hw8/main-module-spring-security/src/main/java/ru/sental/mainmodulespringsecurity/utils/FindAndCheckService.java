package ru.sental.mainmodulespringsecurity.utils;

import ru.sental.mainmodulespringsecurity.model.entity.Armor;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterClass;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterRace;
import ru.sental.mainmodulespringsecurity.model.entity.Equipment;
import ru.sental.mainmodulespringsecurity.model.entity.GameCharacter;
import ru.sental.mainmodulespringsecurity.model.entity.Monster;
import ru.sental.mainmodulespringsecurity.model.entity.UserAccount;
import ru.sental.mainmodulespringsecurity.model.entity.Weapon;

public interface FindAndCheckService {
    UserAccount findAndCheckUser(long userId);

    UserAccount findAndCheckUser(String email);

    GameCharacter findAndCheckGameCharacter(long characterId);

    Armor findAndCheckArmor(long armorId);

    CharacterClass findAndCheckCharacterClass(long classId);

    CharacterRace findAndCheckCharacterRace(long raceId);

    Equipment findAndCheckEquipment(long equipmentId);

    Monster findAndCheckMonster(long monsterId);

    Weapon findAndCheckWeapon(long weaponId);
}
