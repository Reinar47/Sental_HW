package ru.sental.mainmodulespringsecurity.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAccountRequest {

    private String firstName;

    private String lastName;

    private String nickName;

    private String password;

    private String userRole;

    private String email;
}
