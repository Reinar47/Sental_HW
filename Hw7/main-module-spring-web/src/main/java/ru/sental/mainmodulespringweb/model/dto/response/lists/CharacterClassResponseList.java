package ru.sental.mainmodulespringweb.model.dto.response.lists;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.sental.mainmodulespringweb.model.dto.response.CharacterClassResponse;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CharacterClassResponseList {

    List<CharacterClassResponse> items;
}
