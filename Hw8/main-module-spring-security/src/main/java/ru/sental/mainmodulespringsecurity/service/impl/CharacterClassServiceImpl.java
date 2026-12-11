package ru.sental.mainmodulespringsecurity.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringsecurity.model.dto.request.CharacterClassRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.CharacterClassResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.CharacterClassResponseList;
import ru.sental.mainmodulespringsecurity.model.entity.CharacterClass;
import ru.sental.mainmodulespringsecurity.mapper.CharacterClassMapper;
import ru.sental.mainmodulespringsecurity.repository.CharacterClassRepository;
import ru.sental.mainmodulespringsecurity.service.CharacterClassService;
import ru.sental.mainmodulespringsecurity.utils.FindAndCheckService;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CharacterClassServiceImpl implements CharacterClassService {

    private final CharacterClassRepository characterClassRepository;
    private final CharacterClassMapper characterClassMapper;
    private final FindAndCheckService findAndCheckService;

    @Override
    @Transactional
    public CharacterClassResponse create(CharacterClassRequest request) {

        CharacterClass characterClass = characterClassMapper.toNewCharacterClass(request);
        characterClassRepository.save(characterClass);

        return characterClassMapper.toCharacterClassResponse(characterClass);
    }

    @Override
    public CharacterClassResponse getById(long id) {

        CharacterClass characterClass = findAndCheckService.findAndCheckCharacterClass(id);

        return characterClassMapper.toCharacterClassResponse(characterClass);
    }

    @Override
    public CharacterClassResponseList findAll() {

        List<CharacterClass> characterClasses = characterClassRepository.findAll();

        List<CharacterClassResponse> characterClassResponseList = characterClassMapper.toCharacterClassResponseList(characterClasses);

        return new CharacterClassResponseList(characterClassResponseList);
    }

    @Override
    @Transactional
    public CharacterClassResponse update(long id, CharacterClassRequest request) {

        CharacterClass existingCharacterClass = findAndCheckService.findAndCheckCharacterClass(id);

        existingCharacterClass.setClassName(request.getClassName());
        existingCharacterClass.setClassDescription(request.getClassDescription());

        characterClassRepository.save(existingCharacterClass);

        return characterClassMapper.toCharacterClassResponse(existingCharacterClass);
    }

    @Override
    @Transactional
    public void delete(long id) {

        CharacterClass characterClass = findAndCheckService.findAndCheckCharacterClass(id);

        characterClassRepository.delete(characterClass.getClassId());
    }
}
