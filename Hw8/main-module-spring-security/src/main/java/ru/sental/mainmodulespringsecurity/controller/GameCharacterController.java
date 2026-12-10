package ru.sental.mainmodulespringsecurity.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.sental.mainmodulespringsecurity.model.dto.request.GameCharacterRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.GameCharacterResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.GameCharacterResponseList;
import ru.sental.mainmodulespringsecurity.service.GameCharacterService;
import ru.sental.mainmodulespringsecurity.utils.messages.SimpleMessageResponse;

@RestController
@RequestMapping("/api/characters")
@RequiredArgsConstructor
public class GameCharacterController {

    private final GameCharacterService gameCharacterService;

    @PostMapping("/create")
    public ResponseEntity<GameCharacterResponse> create(@RequestBody GameCharacterRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(gameCharacterService.createGameCharacter(request));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<GameCharacterResponse> getById(@PathVariable("id") long id) {

        return ResponseEntity.ok(gameCharacterService.gameCharacterGetById(id));
    }

    @GetMapping("/find-all")
    public ResponseEntity<GameCharacterResponseList> findAll() {

        return ResponseEntity.ok(gameCharacterService.findAllGameCharacters());
    }

    @PutMapping("update/{id}")
    public ResponseEntity<GameCharacterResponse> update(@PathVariable("id") long id,
                                                        @RequestBody GameCharacterRequest request) {

        return ResponseEntity.ok(gameCharacterService.updateGameCharacter(id, request));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<SimpleMessageResponse> delete(@PathVariable("id") long id) {
        gameCharacterService.deleteGameCharacter(id);

        return ResponseEntity.ok(
                new SimpleMessageResponse(String.format("Character with id d% deleted successfully", id)));
    }

    @GetMapping("/{id}/armor")
    public ResponseEntity<GameCharacterResponse> findWithArmor(@PathVariable("id") long id) {

        return ResponseEntity.ok(gameCharacterService.findGameCharacterAndArmorById(id));
    }
}