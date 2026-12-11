package ru.sental.mainmodulespringsecurity.model.dto.response.lists;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.sental.mainmodulespringsecurity.model.dto.response.GameCharacterResponse;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GameCharacterResponseList {

    List<GameCharacterResponse> items;
}
