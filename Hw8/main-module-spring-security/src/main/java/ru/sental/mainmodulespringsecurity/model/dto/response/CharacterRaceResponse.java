package ru.sental.mainmodulespringsecurity.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CharacterRaceResponse {

    private long raceId;

    private String raceName;

    private String raceDescription;

}
