package ru.sental.mainmodulespringorm.testEntityes;

import lombok.Getter;
import ru.sental.mainmodulespringorm.model.constant.ArmorClass;
import ru.sental.mainmodulespringorm.model.constant.UserRole;
import ru.sental.mainmodulespringorm.model.entity.Armor;
import ru.sental.mainmodulespringorm.model.entity.GameCharacter;
import ru.sental.mainmodulespringorm.model.entity.UserAccount;

@Getter
public class EntityGeneratorTest {

    UserAccount user = UserAccount.builder()
            .firstName("Ivan")
            .lastName("Ivanov")
            .nickName("Vasa")
            .password("pass")
            .userRole(UserRole.PLAYER)
            .email("some@mail.ru")
            .userDeleted(false)
            .build();

    GameCharacter gameCharacter = GameCharacter.builder()
            .characterName("HeroOfTheWorld")
            .experience(0)
            .hitPoints(10)
            .maxHitPoints(10)
            .level(1)
            .characterDeleted(false)
            .build();

    Armor armor = Armor.builder()
            .armorName("Chainmail")
            .armorClass(ArmorClass.MAIL)
            .armorWeightLbs(20)
            .armorDescription("Some description")
            .armorEquipped(true)
            .build();

}
