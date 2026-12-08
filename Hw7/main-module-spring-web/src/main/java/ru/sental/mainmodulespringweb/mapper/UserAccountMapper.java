package ru.sental.mainmodulespringweb.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.sental.mainmodulespringweb.model.constant.UserRole;
import ru.sental.mainmodulespringweb.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringweb.model.dto.response.UserAccountResponse;
import ru.sental.mainmodulespringweb.model.entity.GameCharacter;
import ru.sental.mainmodulespringweb.model.entity.Monster;
import ru.sental.mainmodulespringweb.model.entity.UserAccount;
import ru.sental.mainmodulespringweb.exception.WrongTypeException;

import java.util.ArrayList;
import java.util.List;

import static ru.sental.mainmodulespringweb.utils.messages.ExceptionMessages.WRONG_USER_ROLE_TYPE;


@Mapper(componentModel = "spring")
public interface UserAccountMapper {

    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "userDeleted", constant = "false")
    @Mapping(target = "gameCharacters", ignore = true)
    @Mapping(target = "monsters", ignore = true)
    @Mapping(target = "userRole", source = "userAccountRequest", qualifiedByName = "resolveUserRole")
    UserAccount toUserAccountEntity(UserAccountRequest userAccountRequest);

    @Named("resolveUserRole")
    default UserRole resolveUserRole(UserAccountRequest userAccountRequest) {
        if (userAccountRequest.getUserRole() == null) {
            return UserRole.PLAYER;
        }
        if (!userAccountRequest.getUserRole().equalsIgnoreCase("PLAYER") &&
                !userAccountRequest.getUserRole().equalsIgnoreCase("GAME_MASTER")){

            throw new WrongTypeException(WRONG_USER_ROLE_TYPE);
        }
        String role = userAccountRequest.getUserRole();

        return UserRole.valueOf(role.toUpperCase());
    }

    @Mapping(target = "gameCharacters", ignore = true)
    @Mapping(target = "monsters", ignore = true)
    UserAccountResponse toUserAccountResponse(UserAccount userAccount);

    List<UserAccountResponse> toUserAccountResponseList(List<UserAccount> userAccounts);

}

