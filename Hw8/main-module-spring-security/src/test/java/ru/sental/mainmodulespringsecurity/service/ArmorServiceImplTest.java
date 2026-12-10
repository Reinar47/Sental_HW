package ru.sental.mainmodulespringsecurity.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.annotation.Description;
import ru.sental.mainmodulespringsecurity.exception.ResourceNotFoundException;
import ru.sental.mainmodulespringsecurity.mapper.ArmorMapper;
import ru.sental.mainmodulespringsecurity.model.constant.ArmorClass;
import ru.sental.mainmodulespringsecurity.model.dto.request.ArmorRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.ArmorResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.ArmorResponseList;
import ru.sental.mainmodulespringsecurity.model.entity.Armor;
import ru.sental.mainmodulespringsecurity.repository.ArmorRepository;
import ru.sental.mainmodulespringsecurity.service.impl.ArmorServiceImpl;
import ru.sental.mainmodulespringsecurity.testEntityes.EntityGeneratorTest;
import ru.sental.mainmodulespringsecurity.utils.FindAndCheckService;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class ArmorServiceImplTest {

    @Mock
    private ArmorRepository armorRepository;
    @Mock
    private ArmorMapper armorMapper;
    @Mock
    private FindAndCheckService findAndCheckService;

    @InjectMocks
    private ArmorServiceImpl armorService;

    private Armor armor;
    private ArmorResponse armorResponse;
    private ArmorRequest armorRequest;

    @BeforeEach
    void setup() {
        EntityGeneratorTest entityGeneratorTest = new EntityGeneratorTest();

        armor = entityGeneratorTest.getArmor();
        armorRequest = entityGeneratorTest.getArmorRequest();
        armorResponse = entityGeneratorTest.getArmorResponse();

    }


    @Test
    @DisplayName("Создание брони")
    @Description("Проверяет, что при создании брони она правильно мапится и сохраняется в репозитории")
    void create_mapsAndSaves() {
        ArmorRequest request = new ArmorRequest();
        Armor entity = armor;
        entity.setArmorId(1L);
        ArmorResponse response = armorResponse;
        response.setArmorId(1L);

        when(armorMapper.toNewArmor(request)).thenReturn(entity);
        when(armorRepository.save(entity)).thenReturn(entity);
        when(armorMapper.toArmorResponse(entity)).thenReturn(response);

        ArmorResponse result = armorService.create(request);

        assertThat(result.getArmorId()).isEqualTo(1L);
        verify(armorMapper).toNewArmor(request);
        verify(armorRepository).save(entity);
        verify(armorMapper).toArmorResponse(entity);
    }


    @Test
    @DisplayName("Поиск брони с персонажами по ID (существует)")
    @Description("Проверяет, что при наличии брони в базе возвращается ArmorResponse")
    void findByIdWithCharacters_whenExists_returnsResponse() {
        Armor entity = armor;
        entity.setArmorId(2L);
        ArmorResponse response = armorResponse;
        response.setArmorId(2L);

        when(armorRepository.existsById(2L)).thenReturn(true);
        when(armorRepository.findByIdWithCharacters(2L)).thenReturn(entity);
        when(armorMapper.toArmorResponse(entity)).thenReturn(response);

        ArmorResponse result = armorService.findByIdWithCharacters(2L);

        assertThat(result.getArmorId()).isEqualTo(2L);
        verify(armorRepository).existsById(2L);
        verify(armorRepository).findByIdWithCharacters(2L);
        verify(armorMapper).toArmorResponse(entity);
    }

    @Test
    @DisplayName("Поиск несуществующей брони по ID")
    @Description("Проверяет, что при отсутствии брони в базе выбрасывается ResourceNotFoundException")
    void findByIdWithCharacters_whenNotExists_throwsResourceNotFound() {
        when(armorRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> armorService.findByIdWithCharacters(99L))
                .isInstanceOf(ResourceNotFoundException.class);

        verify(armorRepository).existsById(99L);
        verify(armorRepository, never()).findByIdWithCharacters(anyLong());
        verifyNoInteractions(armorMapper);
    }

    @Test
    @DisplayName("Получение брони по ID")
    @Description("Проверяет, что метод findAndCheckService вызывается и результат мапится в ArmorResponse")
    void getById_callsFindAndCheckAndMaps() {
        Armor entity = armor;
        entity.setArmorId(3L);
        ArmorResponse response = armorResponse;
        response.setArmorId(3L);

        when(findAndCheckService.findAndCheckArmor(3L)).thenReturn(entity);
        when(armorMapper.toArmorResponse(entity)).thenReturn(response);

        ArmorResponse result = armorService.getById(3L);

        assertThat(result.getArmorId()).isEqualTo(3L);
        verify(findAndCheckService).findAndCheckArmor(3L);
        verify(armorMapper).toArmorResponse(entity);
        verifyNoInteractions(armorRepository);
    }

    @Test
    @DisplayName("Получение списка всей брони")
    @Description("Проверяет, что метод findAll репозитория вызывается и список сущностей мапится в ArmorResponseList")
    void findAll_callsRepositoryAndMaps() {
        List<Armor> entities = List.of(armor);
        ArmorResponse response = armorResponse;
        response.setArmorId(1L);
        List<ArmorResponse> responses = List.of(response);

        when(armorRepository.findAll()).thenReturn(entities);
        when(armorMapper.toArmorResponseList(entities)).thenReturn(responses);

        ArmorResponseList result = armorService.findAll();

        assertThat(result).isNotNull();
        verify(armorRepository).findAll();
        verify(armorMapper).toArmorResponseList(entities);
    }

    @Test
    @DisplayName("Обновление данных брони")
    @Description("Проверяет, что поля брони обновляются и сохраняются в базе данных")
    void update_setsFieldsAndSaves() {
        ArmorRequest request = armorRequest;

        Armor existing = armor;
        existing.setArmorId(4L);
        ArmorResponse response = armorResponse;
        response.setArmorId(4L);

        when(findAndCheckService.findAndCheckArmor(4L)).thenReturn(existing);
        when(armorRepository.save(existing)).thenReturn(existing);
        when(armorMapper.toArmorResponse(existing)).thenReturn(response);

        ArmorResponse result = armorService.update(4L, request);

        assertThat(result.getArmorId()).isEqualTo(4L);
        assertThat(existing.getArmorName()).isEqualTo("Some armor");
        assertThat(existing.getArmorClass()).isEqualTo(ArmorClass.PLATE);
        assertThat(existing.getArmorWeightLbs()).isEqualTo(50);
        assertThat(existing.getArmorDescription()).isEqualTo("some desc");
        verify(findAndCheckService).findAndCheckArmor(4L);
        verify(armorRepository).save(existing);
        verify(armorMapper).toArmorResponse(existing);
    }


    @Test
    @DisplayName("Удаление брони по ID")
    @Description("Проверяет, что метод findAndCheckService вызывается и броня удаляется из репозитория")
    void delete_callsFindAndCheckAndRepositoryDelete() {
        Armor testArmor = armor;
        testArmor.setArmorId(5L);

        when(findAndCheckService.findAndCheckArmor(5L)).thenReturn(testArmor);

        armorService.delete(5L);

        verify(findAndCheckService).findAndCheckArmor(5L);
        verify(armorRepository).delete(5L);
    }
}