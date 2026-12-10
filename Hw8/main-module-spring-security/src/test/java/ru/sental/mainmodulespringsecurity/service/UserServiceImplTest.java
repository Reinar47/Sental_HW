package ru.sental.mainmodulespringsecurity.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Description;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.sental.mainmodulespringsecurity.exception.EntityAlreadyExists;
import ru.sental.mainmodulespringsecurity.mapper.GameCharacterMapper;
import ru.sental.mainmodulespringsecurity.mapper.UserAccountMapper;
import ru.sental.mainmodulespringsecurity.mapper.MonsterMapper;
import ru.sental.mainmodulespringsecurity.model.constant.UserRole;
import ru.sental.mainmodulespringsecurity.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.UserAccountResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.UserAccountResponseList;
import ru.sental.mainmodulespringsecurity.model.dto.response.shortResponses.GameCharacterShortResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.shortResponses.MonsterShortResponse;
import ru.sental.mainmodulespringsecurity.model.entity.GameCharacter;
import ru.sental.mainmodulespringsecurity.model.entity.Monster;
import ru.sental.mainmodulespringsecurity.model.entity.UserAccount;
import ru.sental.mainmodulespringsecurity.repository.UserAccountRepository;
import ru.sental.mainmodulespringsecurity.service.impl.UserServiceImpl;
import ru.sental.mainmodulespringsecurity.testEntityes.EntityGeneratorTest;
import ru.sental.mainmodulespringsecurity.utils.FindAndCheckService;
import ru.sental.mainmodulespringsecurity.utils.TypeEntityCheck;
import ru.sental.mainmodulespringsecurity.exception.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserAccountRepository userAccountRepository;
    @Mock
    private UserAccountMapper userAccountMapper;
    @Mock
    private GameCharacterMapper gameCharacterMapper;
    @Mock
    private MonsterMapper monsterMapper;
    @Mock
    private FindAndCheckService findAndCheckService;
    @Mock
    private TypeEntityCheck typeEntityCheck;
    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    UserAccountRequest userAccountRequestPlayer;
    UserAccountResponse userAccountResponsePlayer;
    UserAccountResponse userAccountResponseSecond;
    UserAccount userAccountPlayer;
    UserAccount userAccountMaster;

    @BeforeEach
    void setup() {
        EntityGeneratorTest entityGeneratorTest = new EntityGeneratorTest();

        userAccountRequestPlayer = entityGeneratorTest.getUserAccountRequestPlayer();
        userAccountResponsePlayer = entityGeneratorTest.getUserAccountResponsePlayer();
        userAccountResponseSecond = entityGeneratorTest.getUserAccountResponseMaster();
        userAccountPlayer = entityGeneratorTest.getUserPlayer();
        userAccountMaster = entityGeneratorTest.getUserMaster();

    }

    @Test
    @DisplayName("Создание пользователя с существующим email")
    @Description("Проверяет, что при попытке создания пользователя с уже зарегистрированным email выбрасывается EntityAlreadyExists")
    void create_whenEmailExists_throwsEntityAlreadyExists() {
        UserAccountRequest request = userAccountRequestPlayer;
        request.setEmail("dup@mail.ru");

        when(userAccountRepository.findByEmail("dup@mail.ru"))
                .thenReturn(Optional.of(new UserAccount()));

        assertThatThrownBy(() -> userService.create(request))
                .isInstanceOf(EntityAlreadyExists.class);

        verify(userAccountRepository).findByEmail("dup@mail.ru");
        verify(userAccountRepository, never()).save(any());
        verifyNoInteractions(userAccountMapper);
    }

    @Test
    @DisplayName("Создание пользователя с новым email")
    @Description("Проверяет, что при создании пользователя с уникальным email он сохраняется и возвращается UserAccountResponse")
    void create_whenEmailIsNew_savesAndReturnsResponse() {
        UserAccountRequest request = userAccountRequestPlayer;

        UserAccount entity = userAccountPlayer;
        entity.setUserId(1L);
        UserAccountResponse response = userAccountResponsePlayer;
        response.setUserId(1L);

        when(userAccountRepository.findByEmail("player@mail.ru")).thenReturn(Optional.empty());
        when(userAccountMapper.toUserAccountEntity(request)).thenReturn(entity);
        when(userAccountRepository.save(entity)).thenReturn(entity);
        when(userAccountMapper.toUserAccountResponse(entity)).thenReturn(response);
        when(passwordEncoder.encode(request.getPassword())).thenReturn("encodedPassword");

        UserAccountResponse result = userService.create(request);

        assertThat(result.getUserId()).isEqualTo(1L);
        verify(userAccountRepository).findByEmail("player@mail.ru");
        verify(userAccountMapper).toUserAccountEntity(request);
        verify(userAccountRepository).save(entity);
        verify(userAccountMapper).toUserAccountResponse(entity);
    }


    @Test
    @DisplayName("Поиск пользователя и его персонажей по ID")
    @Description("Проверяет, что при наличии пользователя в базе возвращается UserAccountResponse с персонажами")
    void findUserAndHisCharactersById_whenFound_returnsResponse() {
        UserAccount entity = userAccountPlayer;
        entity.setUserId(2L);
        UserAccountResponse response = userAccountResponsePlayer;
        response.setUserId(2L);

        when(userAccountRepository.findUserAndHisCharactersById(2L)).thenReturn(Optional.of(entity));
        when(userAccountMapper.toUserAccountResponse(entity)).thenReturn(response);

        UserAccountResponse result = userService.findUserAndHisCharactersById(2L);

        assertThat(result.getUserId()).isEqualTo(2L);
        verify(userAccountRepository).findUserAndHisCharactersById(2L);
        verify(userAccountMapper).toUserAccountResponse(entity);
    }

    @Test
    @DisplayName("Поиск несуществующего пользователя по ID")
    @Description("Проверяет, что при отсутствии пользователя в базе выбрасывается ResourceNotFoundException")
    void findUserAndHisCharactersById_whenNotFound_throwsResourceNotFound() {
        when(userAccountRepository.findUserAndHisCharactersById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.findUserAndHisCharactersById(99L))
                .isInstanceOf(ResourceNotFoundException.class);

        verify(userAccountRepository).findUserAndHisCharactersById(99L);
        verifyNoInteractions(userAccountMapper);
    }


    @Test
    @DisplayName("Поиск всех пользователей по никнейму")
    @Description("Проверяет, что метод корректно вызывает репозиторий и маппит список сущностей в список ответов")
    void findAllUsersByNickName_callsRepositoryAndMaps() {
        List<UserAccount> entities = List.of(userAccountPlayer, userAccountMaster);
        UserAccountResponse uar1 = userAccountResponsePlayer;
        UserAccountResponse uar2 = userAccountResponseSecond;
        uar1.setUserId(1L);
        uar2.setUserId(2L);

        List<UserAccountResponse> responses = List.of(uar1, uar2);

        when(userAccountRepository.findUserByNickName("Vasa")).thenReturn(entities);
        when(userAccountMapper.toUserAccountResponseList(entities)).thenReturn(responses);

        UserAccountResponseList result = userService.findAllUsersByNickName("Vasa");

        assertThat(result).isNotNull();
        verify(userAccountRepository).findUserByNickName("Vasa");
        verify(userAccountMapper).toUserAccountResponseList(entities);
    }

    @Test
    @DisplayName("Получение пользователя по ID")
    @Description("Проверяет, что метод findAndCheckService вызывается и результат мапится в UserAccountResponse")
    void getById_callsFindAndCheckAndMaps() {
        UserAccount entity = userAccountPlayer;
        entity.setUserId(3L);
        UserAccountResponse response = userAccountResponsePlayer;
        response.setUserId(3L);

        List<GameCharacter> characterList = new ArrayList<>();
        List<GameCharacterShortResponse> gameCharacterShortList = new ArrayList<>();

        List<Monster> monsterList = new ArrayList<>();
        List<MonsterShortResponse> monsterShortList = new ArrayList<>();

        when(gameCharacterMapper.toGameCharacterShortResponseList(characterList)).thenReturn(gameCharacterShortList);
        when(monsterMapper.toMonsterShortResponseList(monsterList)).thenReturn(monsterShortList);
        when(findAndCheckService.findAndCheckUser(3L)).thenReturn(entity);
        when(userAccountMapper.toUserAccountResponse(entity)).thenReturn(response);

        UserAccountResponse result = userService.getById(3L);

        assertThat(result.getUserId()).isEqualTo(3L);
        verify(findAndCheckService).findAndCheckUser(3L);
        verify(userAccountMapper).toUserAccountResponse(entity);
        verifyNoInteractions(userAccountRepository);
    }


    @Test
    @DisplayName("Получение списка всех пользователей")
    @Description("Проверяет, что метод findAll репозитория вызывается и список сущностей мапится в UserAccountResponseList")
    void findAll_callsRepositoryAndMaps() {
        List<UserAccount> entities = List.of(userAccountPlayer);
        UserAccountResponse accountResponse = userAccountResponsePlayer;
        accountResponse.setUserId(1L);
        List<UserAccountResponse> responses = List.of(accountResponse);

        when(userAccountRepository.findAll()).thenReturn(entities);
        when(userAccountMapper.toUserAccountResponseList(entities)).thenReturn(responses);

        UserAccountResponseList result = userService.findAll();

        assertThat(result).isNotNull();
        verify(userAccountRepository).findAll();
        verify(userAccountMapper).toUserAccountResponseList(entities);
    }

    @Test
    @DisplayName("Обновление данных пользователя")
    @Description("Проверяет, что поля пользователя обновляются и сохраняются в базе данных")
    void update_setsFieldsAndSaves() {
        UserAccountRequest request = userAccountRequestPlayer;


        UserAccount existing = userAccountPlayer;
        existing.setUserId(4L);

        UserAccountResponse response = UserAccountResponse.builder().userId(4L).build();

        when(findAndCheckService.findAndCheckUser(4L)).thenReturn(existing);
        when(typeEntityCheck.checkUserRole(request, existing))
                .thenReturn(UserRole.PLAYER);
        when(userAccountRepository.save(existing)).thenReturn(existing);
        when(userAccountMapper.toUserAccountResponse(existing)).thenReturn(response);

        UserAccountResponse result = userService.update(4L, request);

        assertThat(result.getUserId()).isEqualTo(4L);
        verify(findAndCheckService).findAndCheckUser(4L);
        verify(typeEntityCheck).checkUserRole(request, existing);
        verify(userAccountRepository).save(existing);
        verify(userAccountMapper).toUserAccountResponse(existing);
    }


    @Test
    @DisplayName("Удаление пользователя по ID")
    @Description("Проверяет, что метод findAndCheckService вызывается и пользователь удаляется из репозитория")
    void delete_callsFindAndCheckAndRepositoryDelete() {
        UserAccount user = userAccountPlayer;
        user.setUserId(5L);

        when(findAndCheckService.findAndCheckUser(5L)).thenReturn(user);

        userService.delete(5L);

        verify(findAndCheckService).findAndCheckUser(5L);
        verify(userAccountRepository).delete(5L);
    }
}