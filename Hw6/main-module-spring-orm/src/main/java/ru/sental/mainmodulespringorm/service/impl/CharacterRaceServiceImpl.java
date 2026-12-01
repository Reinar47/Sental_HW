package ru.sental.mainmodulespringorm.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringorm.model.dto.request.CharacterRaceRequest;
import ru.sental.mainmodulespringorm.model.dto.response.CharacterRaceResponse;
import ru.sental.mainmodulespringorm.model.dto.response.lists.CharacterRaceResponseList;
import ru.sental.mainmodulespringorm.model.entity.CharacterRace;
import ru.sental.mainmodulespringorm.mapper.CharacterRaceMapper;
import ru.sental.mainmodulespringorm.repository.CharacterRaceRepository;
import ru.sental.mainmodulespringorm.service.CharacterRaceService;
import ru.sental.mainmodulespringorm.utils.FindAndCheckService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CharacterRaceServiceImpl implements CharacterRaceService {

    private final CharacterRaceRepository characterRaceRepository;
    private final CharacterRaceMapper characterRaceMapper;
    private final FindAndCheckService findAndCheckService;

    @Override
    @Transactional
    public CharacterRaceResponse create(CharacterRaceRequest request) {

        CharacterRace characterRace = characterRaceMapper.toNewCharacterRace(request);
        characterRaceRepository.save(characterRace);

        return characterRaceMapper.toCharacterRaceResponse(characterRace);
    }

    @Override
    public CharacterRaceResponse getById(long id) {

        CharacterRace characterRace = findAndCheckService.findAndCheckCharacterRace(id);

        return characterRaceMapper.toCharacterRaceResponse(characterRace);
    }

    @Override
    public CharacterRaceResponseList findAll() {

        List<CharacterRace> characterRaces = characterRaceRepository.findAll();

        List<CharacterRaceResponse> characterRaceResponseList = characterRaceMapper.toCharacterRaceResponseList(characterRaces);

        return new CharacterRaceResponseList(characterRaceResponseList);
    }

    @Override
    @Transactional
    public CharacterRaceResponse update(long id, CharacterRaceRequest request) {

        CharacterRace existingCharacterRace = findAndCheckService.findAndCheckCharacterRace(id);

        existingCharacterRace.setRaceName(request.getRaceName());
        existingCharacterRace.setRaceDescription(request.getRaceDescription());

        characterRaceRepository.save(existingCharacterRace);

        return characterRaceMapper.toCharacterRaceResponse(existingCharacterRace);
    }

    @Override
    @Transactional
    public void delete(long id) {

        CharacterRace characterRace = findAndCheckService.findAndCheckCharacterRace(id);

        characterRaceRepository.delete(characterRace.getRaceId());
    }
}
