package ru.sental.mainmodulespringsecurity.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Description;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.junit.jupiter.web.SpringJUnitWebConfig;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.sental.mainmodulespringsecurity.config.RootConfig;
import ru.sental.mainmodulespringsecurity.config.WebConfig;
import ru.sental.mainmodulespringsecurity.config.security.SecurityConfig;
import ru.sental.mainmodulespringsecurity.model.dto.request.LoginRequest;
import ru.sental.mainmodulespringsecurity.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringsecurity.testEntityes.EntityGeneratorTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Testcontainers
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@SpringJUnitWebConfig(classes = {RootConfig.class, WebConfig.class, SecurityConfig.class})
class UserAccountControllerIT {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");


    @DynamicPropertySource
    static void overrideProps(DynamicPropertyRegistry registry) {
        registry.add("PSQL_DATASOURCE_URL", postgres::getJdbcUrl);
        registry.add("PSQL_DATASOURCE_USERNAME", postgres::getUsername);
        registry.add("PSQL_DATASOURCE_PASSWORD", postgres::getPassword);
    }

    @Autowired
    private WebApplicationContext applicationContext;
    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc() {
        return MockMvcBuilders.webAppContextSetup(applicationContext)
                .apply(springSecurity())
                .build();
    }

    UserAccountRequest userAccountRequestPlayer;
    UserAccountRequest userAccountRequestGameMaster;
    LoginRequest newLoginRequest;

    private static Long userIdPlayer;
    private static String playerJwt;
    private static String gameMasterJwt;


    @BeforeEach
    void setup() {
        EntityGeneratorTest entityGeneratorTest = new EntityGeneratorTest();

        userAccountRequestPlayer = entityGeneratorTest.getUserAccountRequestPlayer();
        userAccountRequestGameMaster = entityGeneratorTest.getUserAccountRequestMaster();

        newLoginRequest = entityGeneratorTest.getNewLoginRequest();

    }

    @Test
    @Order(1)
    @DisplayName("Тест: создаём User с UserRole - PLAYER")
    @Description("Создаём пользователя PLAYER и проверяем правильность создания")
    void createUserPLAYER_returns201() throws Exception {

        MvcResult result = mockMvc().perform(post("/api/users/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userAccountRequestPlayer)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nickName").value("Vasa"))
                .andExpect(jsonPath("$.email").value("player@mail.ru"))
                .andReturn();

        String body = result.getResponse().getContentAsString();
        userIdPlayer = objectMapper.readTree(body).get("userId").asLong();
    }

    @Test
    @Order(2)
    @DisplayName("Тест: создаём User с UserRole - GAME_MASTER")
    @Description("Создаём пользователя GAME_MASTER и проверяем правильность создания")
    void createUserGAME_MASTER_returns201() throws Exception {

        mockMvc().perform(post("/api/users/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userAccountRequestGameMaster)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nickName").value("VanaMaster"))
                .andExpect(jsonPath("$.email").value("gm@mail.ru"))
                .andReturn();
    }

    @Test
    @Order(3)
    @DisplayName("Тест Player: логин и получение токена")
    @Description("Логинимся как Player, и подтверждаем получение токена")
    void loginAsPlayerAndGetToken() throws Exception {
        LoginRequest request = newLoginRequest;
        request.setEmail(userAccountRequestPlayer.getEmail());
        request.setPassword(userAccountRequestPlayer.getPassword());

        MvcResult result = mockMvc().perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andReturn();

        playerJwt = objectMapper
                .readTree(result.getResponse().getContentAsString())
                .get("token").asText();

        assertThat(playerJwt).isNotBlank();
    }

    @Test
    @Order(4)
    @DisplayName("Тест Game master: логин и получение токена")
    @Description("Логинимся как Game master, и подтверждаем получение токена")
    void loginAsMasterAndGetToken() throws Exception {
        LoginRequest request = newLoginRequest;
        request.setEmail(userAccountRequestGameMaster.getEmail());
        request.setPassword(userAccountRequestGameMaster.getPassword());

        MvcResult result = mockMvc().perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andReturn();

        gameMasterJwt = objectMapper
                .readTree(result.getResponse().getContentAsString())
                .get("token").asText();

        assertThat(gameMasterJwt).isNotBlank();
    }

    @Test
    @Order(5)
    @DisplayName("Тест: читаем из БД сохранённого User Player")
    @Description("Читаем из БД проверяем правильность ответа")
    void getUserById_usesSavedId() throws Exception {
        assertThat(userIdPlayer).isNotNull();

        mockMvc().perform(get("/api/users/get/{id}", userIdPlayer)
                        .header("Authorization", "Bearer " + playerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(userIdPlayer));
    }

    @Test
    @Order(6)
    @DisplayName("Тест: изменяем User Player")
    @Description("Изменяем персонажа и проверяем правильность сохранения данных")
    void updateUser_usesSavedId() throws Exception {

        assertThat(userIdPlayer).isNotNull();
        UserAccountRequest update = userAccountRequestPlayer;
        update.setNickName("VasaUpdated");
        update.setFirstName("IvanUpdated");
        update.setLastName("PetrovUpdated");

        mockMvc().perform(put("/api/users/update/{id}", userIdPlayer)
                        .header("Authorization", "Bearer " + playerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(update)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nickName").value("VasaUpdated"))
                .andExpect(jsonPath("$.firstName").value("IvanUpdated"))
                .andExpect(jsonPath("$.lastName").value("PetrovUpdated"));
    }

    @Test
    @Order(7)
    @DisplayName("Тест: GET запрос на /api/users/get/{id} без токена -> 401")
    @Description("Пытаемся отправить запрос без авторизации, проверяем правильность ответа")
    void getWithoutToken_returns401() throws Exception {
        mockMvc().perform(get("/api/users/get/1"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @Order(8)
    @DisplayName("Тест: PLAYER не может удалить Armor -> 403")
    @Description("Пытаемся отправить запрос на удаление Armor, проверяем правильность ответа")
    void playerDeleteArmor_returns403() throws Exception {
        mockMvc().perform(delete("/api/armors/delete/1")
                        .header("Authorization", "Bearer " + playerJwt))
                .andExpect(status().isForbidden());
    }

    @Test
    @Order(9)
    @DisplayName("Тест: GAME_MASTER не может удалить GameCharacter -> 403")
    @Description("Пытаемся отправить запрос на удаление GameCharacter, проверяем правильность ответа")
    void gameMasterDeleteCharacter_returns403() throws Exception {
        mockMvc().perform(delete("/api/characters/delete/1")
                        .header("Authorization", "Bearer " + gameMasterJwt))
                .andExpect(status().isForbidden());
    }

    @Test
    @Order(10)
    @DisplayName("Тест: удаляем User")
    @Description("Удаляем персонажа и проверяем правильность ответа")
    void deleteUser_usesSavedId() throws Exception {

        assertThat(userIdPlayer).isNotNull();

        mockMvc().perform(delete("/api/users/delete/{id}", userIdPlayer)
                        .header("Authorization", "Bearer " + playerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value(String.format("User with id: %d deleted successfully", userIdPlayer)));
    }
}
