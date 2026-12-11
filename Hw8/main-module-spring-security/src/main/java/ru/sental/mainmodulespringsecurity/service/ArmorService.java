package ru.sental.mainmodulespringsecurity.service;


import ru.sental.mainmodulespringsecurity.model.dto.request.ArmorRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.ArmorResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.ArmorResponseList;

public interface ArmorService {

    ArmorResponse create(ArmorRequest request);

    ArmorResponse findByIdWithCharacters(long armorId);

    ArmorResponse getById(long id);

    ArmorResponseList findAll();

    ArmorResponse update(long id, ArmorRequest request);

    void delete(long id);
}
