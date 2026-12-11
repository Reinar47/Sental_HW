package ru.sental.mainmodulespringweb.controller;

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
import ru.sental.mainmodulespringweb.config.RootConfig;
import ru.sental.mainmodulespringweb.config.WebConfig;
import ru.sental.mainmodulespringweb.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringweb.testEntityes.EntityGeneratorTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Testcontainers
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@SpringJUnitWebConfig(classes = {RootConfig.class, WebConfig.class})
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
        return MockMvcBuilders.webAppContextSetup(applicationContext).build();
    }

    UserAccountRequest userAccountRequest;

    private static Long userId;

    @BeforeEach
    void setup() {
        EntityGeneratorTest entityGeneratorTest = new EntityGeneratorTest();

        userAccountRequest = entityGeneratorTest.getUserAccountRequest();

    }

    @Test
    @Order(1)
    @DisplayName("Тест: создаём User")
    @Description("Создаём персонажа и проверяем правильность создания")
    void createUser_returns201() throws Exception {

        MvcResult result = mockMvc().perform(post("/api/users/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userAccountRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nickName").value("Vasa"))
                .andExpect(jsonPath("$.email").value("vasa@mail.ru"))
                .andReturn();

        String body = result.getResponse().getContentAsString();
        userId = objectMapper.readTree(body).get("userId").asLong();
    }

    @Test
    @Order(2)
    @DisplayName("Тест: читаем из БД сохранённого User")
    @Description("Читаем из БД проверяем правильность ответа")
    void getUserById_usesSavedId() throws Exception {
        assertThat(userId).isNotNull();

        mockMvc().perform(get("/api/users/get/{id}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(userId));
    }

    @Test
    @Order(3)
    @DisplayName("Тест: изменяем User")
    @Description("Изменяем персонажа и проверяем правильность сохранения данных")
    void updateUser_usesSavedId() throws Exception {

        assertThat(userId).isNotNull();
        UserAccountRequest update = userAccountRequest;
        update.setNickName("VasaUpdated");
        update.setEmail("vasaUpdated@mail.ru");

        mockMvc().perform(put("/api/users/update/{id}", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(update)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nickName").value("VasaUpdated"))
                .andExpect(jsonPath("$.email").value("vasaUpdated@mail.ru"));
    }

    @Test
    @Order(4)
    @DisplayName("Тест: удаляем User")
    @Description("Удаляем персонажа и проверяем правильность ответа")
    void deleteUser_usesSavedId() throws Exception {

        assertThat(userId).isNotNull();

        mockMvc().perform(delete("/api/users/delete/{id}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value(String.format("User with id: d% deleted successfully", userId)));
    }

}
