package ru.sental.mainmodulespringsecurity.testEntityes;

import lombok.Getter;
import ru.sental.mainmodulespringsecurity.model.constant.ArmorClass;
import ru.sental.mainmodulespringsecurity.model.constant.EquipmentType;
import ru.sental.mainmodulespringsecurity.model.constant.UserRole;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponBonus;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponDmg;
import ru.sental.mainmodulespringsecurity.model.constant.WeaponType;
import ru.sental.mainmodulespringsecurity.model.dto.request.ArmorRequest;
import ru.sental.mainmodulespringsecurity.model.dto.request.GameCharacterRequest;
import ru.sental.mainmodulespringsecurity.model.dto.request.LoginRequest;
import ru.sental.mainmodulespringsecurity.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.GameCharacterResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.UserAccountResponse;
import ru.sental.mainmodulespringsecurity.model.entity.AbilityScores;
import ru.sental.mainmodulespringsecurity.model.entity.Armor;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterClass;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterRace;
import ru.sental.mainmodulespringsecurity.model.entity.Equipment;
import ru.sental.mainmodulespringsecurity.model.entity.GameCharacter;
import ru.sental.mainmodulespringsecurity.model.entity.UserAccount;
import ru.sental.mainmodulespringsecurity.model.entity.Weapon;
import ru.sental.mainmodulespringsecurity.model.dto.response.ArmorResponse;

import java.util.ArrayList;
import java.util.List;

@Getter
public class EntityGeneratorTest {

    UserAccountRequest userAccountRequestPlayer = UserAccountRequest.builder()
            .firstName("Ivan")
            .lastName("Petrov")
            .nickName("Vasa")
            .userRole("PLAYER")
            .password("playerPass")
            .email("player@mail.ru")
            .build();

    UserAccount userPlayer = UserAccount.builder()
            .firstName("Ivan")
            .lastName("Petrov")
            .nickName("Vasa")
            .userRole(UserRole.PLAYER)
            .password("playerPass")
            .email("player@mail.ru")
            .userDeleted(false)
            .build();

    UserAccountResponse userAccountResponsePlayer = UserAccountResponse.builder()
            .firstName("Ivan")
            .lastName("Petrov")
            .nickName("Vasa")
            .userRole("PLAYER")
            .email("player@mail.ru")
            .gameCharacters(new ArrayList<>())
            .monsters(new ArrayList<>())
            .build();

    UserAccountRequest userAccountRequestMaster = UserAccountRequest.builder()
            .firstName("Petr")
            .lastName("Ivanov")
            .nickName("VanaMaster")
            .password("gmPass")
            .userRole("GAME_MASTER")
            .email("gm@mail.ru")
            .build();

    UserAccount userMaster = UserAccount.builder()
            .firstName("Petr")
            .lastName("Ivanov")
            .nickName("VanaMaster")
            .password("gmPass")
            .userRole(UserRole.GAME_MASTER)
            .email("gm@mail.ru")
            .userDeleted(false)
            .build();

    UserAccountResponse userAccountResponseMaster = UserAccountResponse.builder()
            .firstName("Petr")
            .lastName("Ivanov")
            .nickName("VanaMaster")
            .userRole("GAME_MASTER")
            .email("gm@mail.ru")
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

    LoginRequest newLoginRequest = new LoginRequest();

}
