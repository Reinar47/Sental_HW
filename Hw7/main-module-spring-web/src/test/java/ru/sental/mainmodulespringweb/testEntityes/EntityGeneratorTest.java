package ru.sental.mainmodulespringweb.testEntityes;

import lombok.Getter;
import ru.sental.mainmodulespringweb.model.constant.ArmorClass;
import ru.sental.mainmodulespringweb.model.constant.EquipmentType;
import ru.sental.mainmodulespringweb.model.constant.UserRole;
import ru.sental.mainmodulespringweb.model.constant.WeaponBonus;
import ru.sental.mainmodulespringweb.model.constant.WeaponDmg;
import ru.sental.mainmodulespringweb.model.constant.WeaponType;
import ru.sental.mainmodulespringweb.model.dto.request.ArmorRequest;
import ru.sental.mainmodulespringweb.model.dto.request.GameCharacterRequest;
import ru.sental.mainmodulespringweb.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringweb.model.dto.response.GameCharacterResponse;
import ru.sental.mainmodulespringweb.model.dto.response.UserAccountResponse;
import ru.sental.mainmodulespringweb.model.entity.AbilityScores;
import ru.sental.mainmodulespringweb.model.entity.Armor;
import ru.sental.mainmodulespringweb.model.entity.CharacterClass;
import ru.sental.mainmodulespringweb.model.entity.CharacterRace;
import ru.sental.mainmodulespringweb.model.entity.Equipment;
import ru.sental.mainmodulespringweb.model.entity.GameCharacter;
import ru.sental.mainmodulespringweb.model.entity.UserAccount;
import ru.sental.mainmodulespringweb.model.entity.Weapon;
import ru.sental.mainmodulespringweb.model.dto.response.ArmorResponse;

import java.util.ArrayList;
import java.util.List;

@Getter
public class EntityGeneratorTest {

    UserAccount user = UserAccount.builder()
            .firstName("Ivan")
            .lastName("Petrov")
            .nickName("Vasa")
            .password("pass")
            .userRole(UserRole.PLAYER)
            .email("vasa@mail.ru")
            .userDeleted(false)
            .build();

    UserAccount userSecond = UserAccount.builder()
            .firstName("Petr")
            .lastName("Ivanov")
            .nickName("Vana")
            .password("pass")
            .userRole(UserRole.GAME_MASTER)
            .email("vana@mail.ru")
            .userDeleted(false)
            .build();

    UserAccountRequest userAccountRequest = UserAccountRequest.builder()
            .firstName("Ivan")
            .lastName("Petrov")
            .nickName("Vasa")
            .password("pass")
            .userRole("PLAYER")
            .email("vasa@mail.ru")
            .build();

    UserAccountResponse userAccountResponse = UserAccountResponse.builder()
            .nickName("Vasa")
            .firstName("Ivan")
            .lastName("Petrov")
            .userRole("PLAYER")
            .email("vasa@mail.ru")
            .gameCharacters(new ArrayList<>())
            .monsters(new ArrayList<>())
            .build();

    UserAccountResponse userAccountResponseSecond = UserAccountResponse.builder()
            .nickName("Vana")
            .firstName("Petr")
            .lastName("Ivanov")
            .userRole("GAME_MASTER")
            .email("vana@mail.ru")
            .gameCharacters(new ArrayList<>())
            .monsters(new ArrayList<>())
            .build();

    AbilityScores abilityScores = AbilityScores.builder()
            .abilityScorePoints(15)
            .strengthValue(10)
            .strengthModifier(0)
            .dexterityValue(10)
            .dexterityModifier(0)
            .constitutionValue(10)
            .constitutionModifier(0)
            .intelligenceValue(10)
            .intelligenceModifier(0)
            .wisdomValue(10)
            .wisdomModifier(0)
            .charismaValue(10)
            .charismaModifier(0)
            .build();

    GameCharacter gameCharacter = GameCharacter.builder()
            .characterName("HeroOfTheWorld")
            .experience(0)
            .hitPoints(10)
            .maxHitPoints(10)
            .level(1)
            .characterDeleted(false)
            .build();

    CharacterRace race = CharacterRace.builder()
            .raceName("Human")
            .raceDescription("some desc")
            .build();

    CharacterClass characterClass = CharacterClass.builder()
            .className("Fighter")
            .classDescription("some desc")
            .build();

    Armor armor = Armor.builder()
            .armorName("Some armor")
            .armorClass(ArmorClass.PLATE)
            .armorWeightLbs(50)
            .armorDescription("some desc")
            .armorEquipped(false)
            .build();

    ArmorRequest armorRequest = ArmorRequest.builder()
            .armorName("Some armor")
            .armorClass("PLATE")
            .armorWeightLbs(50)
            .armorDescription("some desc")
            .armorEquipped(false)
            .build();

    ArmorResponse armorResponse = ArmorResponse.builder()
            .armorName("Some armor")
            .armorClass(ArmorClass.PLATE)
            .armorWeightLbs(50)
            .armorDescription("some desc")
            .armorEquipped(false)
            .build();

    GameCharacterRequest gameCharacterRequest = GameCharacterRequest.builder()
            .characterName("HeroOfTheWorld")
            .experience(0)
            .hitPoints(10)
            .maxHitPoints(10)
            .level(1)
            .characterDeleted(false)
            .build();

    Weapon weapon = Weapon.builder()
            .weaponName("Sword")
            .weaponDamage(WeaponDmg.dmg_1d8)
            .weaponBonus(WeaponBonus.bonus_1)
            .weaponType(WeaponType.MELEE)
            .weaponDescription("some desc")
            .weaponEquipped(false)
            .weaponRangeFt(5)
            .weaponWeightLbs(1)
            .build();

    Equipment equipment = Equipment.builder()
            .equipmentName("some equipment")
            .equipmentDescription("some desc")
            .equipmentAmount(1)
            .equipmentType(EquipmentType.COINS)
            .build();

    GameCharacterResponse gameCharacterResponse = GameCharacterResponse.builder()
            .characterName("HeroOfTheWorld")
            .experience(0)
            .hitPoints(10)
            .maxHitPoints(10)
            .level(1)
            .characterDeleted(false)
            .abilityScores(abilityScores)
            .characterRace(race)
            .armor(armor)
            .weapons(List.of(weapon))
            .build();


}
