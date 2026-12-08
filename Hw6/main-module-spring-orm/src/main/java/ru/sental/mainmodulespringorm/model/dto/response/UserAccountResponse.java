package ru.sental.mainmodulespringorm.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import ru.sental.mainmodulespringorm.model.entity.GameCharacter;
import ru.sental.mainmodulespringorm.model.entity.Monster;

import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAccountResponse {

    private Long userId;

    private String nickName;

    private String firstName;

    private String lastName;

    private String userRole;

    private String email;

    private List<GameCharacter> gameCharacters;

    private List<Monster> monsters;

}
