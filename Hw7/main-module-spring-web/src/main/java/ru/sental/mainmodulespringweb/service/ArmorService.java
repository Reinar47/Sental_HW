package ru.sental.mainmodulespringweb.service;


import ru.sental.mainmodulespringweb.model.dto.request.ArmorRequest;
import ru.sental.mainmodulespringweb.model.dto.response.ArmorResponse;
import ru.sental.mainmodulespringweb.model.dto.response.lists.ArmorResponseList;

public interface ArmorService {

    ArmorResponse create(ArmorRequest request);

    ArmorResponse findByIdWithCharacters(long armorId);

    ArmorResponse getById(long id);

    ArmorResponseList findAll();

    ArmorResponse update(long id, ArmorRequest request);

    void delete(long id);
}
