package ru.sental.mainmodulespringorm;

import jdk.jfr.Name;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseAutoConfiguration;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Description;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import ru.sental.mainmodulespringorm.model.entity.Armor;
import ru.sental.mainmodulespringorm.model.entity.GameCharacter;
import ru.sental.mainmodulespringorm.model.entity.UserAccount;
import ru.sental.mainmodulespringorm.repository.impl.ArmorRepositoryImpl;
import ru.sental.mainmodulespringorm.repository.impl.GameCharacterRepositoryImpl;
import ru.sental.mainmodulespringorm.repository.impl.UserAccountRepositoryImpl;
import ru.sental.mainmodulespringorm.testEntityes.EntityGeneratorTest;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")
@Import({UserAccountRepositoryImpl.class, GameCharacterRepositoryImpl.class, ArmorRepositoryImpl.class})
@DataJpaTest(showSql = false, excludeAutoConfiguration = LiquibaseAutoConfiguration.class)
class RepositoryTest {

    @Autowired
    private TestEntityManager testEntityManager;

    @Autowired
    private UserAccountRepositoryImpl accountRepository;

    @Autowired
    private GameCharacterRepositoryImpl characterRepository;

    @Autowired
    private ArmorRepositoryImpl armorRepository;

    private UserAccount user;
    private GameCharacter testGameCharacter;
    private Armor armor;

    @BeforeEach
    void setup() {
        EntityGeneratorTest entityGeneratorTest = new EntityGeneratorTest();
        user = entityGeneratorTest.getUser();
        testGameCharacter = entityGeneratorTest.getGameCharacter();
        armor = entityGeneratorTest.getArmor();
    }

    @Test
    @DisplayName("Тест: user + gameCharacters")
    @Description("Проверка что у пользователя, есть связанная сущность gameCharacters")
    void findUserAndHisCharactersById_loadsLazyCollection() {

        testEntityManager.persist(user);

        testGameCharacter.setUserAccount(user);

        testEntityManager.persist(testGameCharacter);
        testEntityManager.flush();
        testEntityManager.clear();

        UserAccount loaded = accountRepository.findUserAndHisCharactersById(user.getUserId()).get();
        assertThat(loaded.getGameCharacters()).hasSize(1);
    }

    @Test
    @DisplayName("Тест: user + armor")
    @Description("Проверка что у персонажа, есть связанная сущность armor, и этой сущности корректное название")
    void gameCharacter_findByIdWithArmor_fetchesArmorInOneQuery() {

        testEntityManager.persist(armor);

        testEntityManager.persist(user);

        testGameCharacter.setUserAccount(user);
        testGameCharacter.setArmor(armor);

        testEntityManager.persist(testGameCharacter);
        testEntityManager.flush();
        testEntityManager.clear();

        GameCharacter loaded = characterRepository.findGameCharacterAndArmorById(testGameCharacter.getCharacterId());
        assertThat(loaded.getArmor()).isNotNull();
        assertThat(loaded.getArmor().getArmorName()).isEqualTo("Chainmail");
    }

    @Test
    @DisplayName("Тест: armor + characters")
    @Description("Проверка что у armor, есть связанная сущность gameCharacter")
    void armor_findByIdWithCharacters_loadsEntityGraph() {

        testEntityManager.persist(armor);

        testEntityManager.persist(user);

        testGameCharacter.setUserAccount(user);
        testGameCharacter.setArmor(armor);

        testEntityManager.persist(testGameCharacter);
        testEntityManager.flush();
        testEntityManager.clear();

        Armor loaded = armorRepository.findByIdWithCharacters(armor.getArmorId());
        assertThat(loaded.getGameCharacter()).hasSize(1);
    }
}