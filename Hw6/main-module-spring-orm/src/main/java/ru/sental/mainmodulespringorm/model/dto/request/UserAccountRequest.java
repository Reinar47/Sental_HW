package ru.sental.mainmodulespringorm.model.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserAccountRequest {

    private String firstName;

    private String lastName;

    private String nickName;

    private String password;

    private String userRole;

    private String email;
}
