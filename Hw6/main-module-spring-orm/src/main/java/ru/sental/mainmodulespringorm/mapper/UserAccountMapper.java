package ru.sental.mainmodulespringorm.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.sental.mainmodulespringorm.model.constant.UserRole;
import ru.sental.mainmodulespringorm.model.dto.request.UserAccountRequest;
import ru.sental.mainmodulespringorm.model.dto.response.UserAccountResponse;
import ru.sental.mainmodulespringorm.model.entity.GameCharacter;
import ru.sental.mainmodulespringorm.model.entity.Monster;
import ru.sental.mainmodulespringorm.model.entity.UserAccount;
import ru.sental.mainmodulespringorm.exception.WrongTypeException;

import java.util.ArrayList;
import java.util.List;

import static ru.sental.mainmodulespringorm.utils.messages.ExceptionMessages.WRONG_USER_ROLE_TYPE;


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


    /**
     * У игрока не может быть списка монстров, а у мастера - списка игроков
     */
    @Mapping(target = "gameCharacters", source = "userAccount",  qualifiedByName = "resolveGameCharacters")
    @Mapping(target = "monsters", source = "userAccount",  qualifiedByName = "resolveMonsters")
    UserAccountResponse toUserAccountResponse(UserAccount userAccount);

    List<UserAccountResponse> toUserAccountResponseList(List<UserAccount> userAccounts);

    @Named("resolveGameCharacters")
    default List<GameCharacter> resolveGameCharacters(UserAccount userAccount) {
        if (userAccount.getUserRole().equals(UserRole.PLAYER)){
            return userAccount.getGameCharacters();
        }
        return new ArrayList<>();
    }

    @Named("resolveMonsters")
    default List<Monster> resolveMonsters(UserAccount userAccount){
        if (userAccount.getUserRole().equals(UserRole.GAME_MASTER)){
            return userAccount.getMonsters();
        }
        return new ArrayList<>();
    }

}

