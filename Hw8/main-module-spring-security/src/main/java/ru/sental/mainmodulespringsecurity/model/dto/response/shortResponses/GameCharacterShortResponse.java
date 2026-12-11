package ru.sental.mainmodulespringsecurity.model.dto.response.shortResponses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GameCharacterShortResponse {

    private long characterId;

    private String characterName;

    private int level;

    private String characterRace;

    private String characterClass;

    private Long userAccountId;
}
