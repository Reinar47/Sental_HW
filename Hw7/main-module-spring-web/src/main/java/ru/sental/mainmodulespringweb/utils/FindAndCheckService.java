package ru.sental.mainmodulespringweb.utils;

import ru.sental.mainmodulespringweb.model.entity.Armor;
import ru.sental.mainmodulespringweb.model.entity.CharacterClass;
import ru.sental.mainmodulespringweb.model.entity.CharacterRace;
import ru.sental.mainmodulespringweb.model.entity.Equipment;
import ru.sental.mainmodulespringweb.model.entity.GameCharacter;
import ru.sental.mainmodulespringweb.model.entity.Monster;
import ru.sental.mainmodulespringweb.model.entity.UserAccount;
import ru.sental.mainmodulespringweb.model.entity.Weapon;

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
