package ru.sental.mainmodulespringweb.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.sental.mainmodulespringweb.model.dto.response.shortResponses.GameCharacterShortResponse;
import ru.sental.mainmodulespringweb.model.dto.response.shortResponses.MonsterShortResponse;
import ru.sental.mainmodulespringweb.model.entity.GameCharacter;
import ru.sental.mainmodulespringweb.model.entity.Monster;

import java.util.List;

@Getter
@Setter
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

    private List<GameCharacterShortResponse> gameCharacters;

    private List<MonsterShortResponse> monsters;

}
