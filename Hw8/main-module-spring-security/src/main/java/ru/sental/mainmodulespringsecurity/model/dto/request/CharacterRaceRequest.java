package ru.sental.mainmodulespringsecurity.model.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CharacterRaceRequest {

    private String raceName;

    private String raceDescription;
}
