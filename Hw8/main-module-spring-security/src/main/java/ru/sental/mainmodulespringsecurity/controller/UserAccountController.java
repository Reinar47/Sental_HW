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
import ru.sental.mainmodulespringsecurity.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.UserAccountResponse;
import ru.sental.mainmodulespringsecurity.model.dto.response.lists.UserAccountResponseList;
import ru.sental.mainmodulespringsecurity.service.UserService;
import ru.sental.mainmodulespringsecurity.utils.messages.SimpleMessageResponse;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserAccountController {

    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserAccountResponse> create(@RequestBody UserAccountRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.create(request));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<UserAccountResponse> getById(@PathVariable("id") long id) {

        return ResponseEntity.ok(userService.getById(id));
    }

    @GetMapping("/get-nickname/{nickName}")
    public ResponseEntity<UserAccountResponseList> getByNickName(@PathVariable("nickName") String nickName) {

        return ResponseEntity.ok(userService.findAllUsersByNickName(nickName));
    }

    @GetMapping("/find-all")
    public ResponseEntity<UserAccountResponseList> findAll() {

        return ResponseEntity.ok(userService.findAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<UserAccountResponse> update(@PathVariable("id") long id,
                                                      @RequestBody UserAccountRequest request) {
        return ResponseEntity.ok(userService.update(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<SimpleMessageResponse> delete(@PathVariable("id") long id) {
        userService.delete(id);

        return ResponseEntity.ok(new SimpleMessageResponse(String.format("User with id: %d deleted successfully", id)));
    }

    @GetMapping("/{id}/characters")
    public ResponseEntity<UserAccountResponse> findWithCharacters(@PathVariable("id") long id) {

        return ResponseEntity.ok(userService.findUserAndHisCharactersById(id));
    }
}