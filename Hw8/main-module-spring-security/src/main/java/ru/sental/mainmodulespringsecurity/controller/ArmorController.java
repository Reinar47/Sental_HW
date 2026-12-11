package ru.sental.mainmodulespringsecurity.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.sental.mainmodulespringsecurity.model.dto.request.ArmorRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.ArmorResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.ArmorResponseList;
import ru.sental.mainmodulespringsecurity.service.ArmorService;
import ru.sental.mainmodulespringsecurity.utils.messages.SimpleMessageResponse;

@RestController
@RequestMapping("/api/armors")
@RequiredArgsConstructor
public class ArmorController {

    private final ArmorService armorService;

    @PostMapping("/create")
    public ResponseEntity<ArmorResponse> create(@RequestBody ArmorRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(armorService.create(request));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ArmorResponse> getById(@PathVariable("id") long id) {

        return ResponseEntity.ok(armorService.getById(id));
    }

    @GetMapping("/find-all")
    public ResponseEntity<ArmorResponseList> findAll() {

        return ResponseEntity.ok(armorService.findAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ArmorResponse> update(@PathVariable("id") long id,
                                                @RequestBody ArmorRequest request) {

        return ResponseEntity.ok(armorService.update(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<SimpleMessageResponse> delete(@PathVariable("id") long id) {
        armorService.delete(id);

        return ResponseEntity.ok(new SimpleMessageResponse(String.format("Armor with id: %d deleted successfully", id)));
    }

    @GetMapping("/{id}/characters")
    public ResponseEntity<ArmorResponse> findWithCharacters(@PathVariable("id") long id) {
        return ResponseEntity.ok(armorService.findByIdWithCharacters(id));
    }
}