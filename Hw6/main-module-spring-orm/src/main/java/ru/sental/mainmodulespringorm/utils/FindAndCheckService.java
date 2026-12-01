package ru.sental.mainmodulespringorm.utils;

import ru.sental.mainmodulespringorm.model.entity.Armor;
import ru.sental.mainmodulespringorm.model.entity.CharacterClass;
import ru.sental.mainmodulespringorm.model.entity.CharacterRace;
import ru.sental.mainmodulespringorm.model.entity.Equipment;
import ru.sental.mainmodulespringorm.model.entity.Monster;
import ru.sental.mainmodulespringorm.model.entity.UserAccount;
import ru.sental.mainmodulespringorm.model.entity.Weapon;

public interface FindAndCheckService {
    UserAccount findAndCheckUser(long userId);

    UserAccount findAndCheckUser(String email);

    void findAndCheckGameCharacter(long characterId);

    Armor findAndCheckArmor(long armorId);

    CharacterClass findAndCheckCharacterClass(long classId);

    CharacterRace findAndCheckCharacterRace(long raceId);

    Equipment findAndCheckEquipment(long equipmentId);

    Monster findAndCheckMonster(long monsterId);

    Weapon findAndCheckWeapon(long weaponId);
}
