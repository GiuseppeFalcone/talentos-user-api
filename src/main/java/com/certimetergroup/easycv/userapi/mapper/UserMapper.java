package com.certimetergroup.easycv.userapi.mapper;

import com.certimetergroup.easycv.commons.response.authentication.RefreshToken;
import com.certimetergroup.easycv.commons.response.dto.user.CreateUserDto;
import com.certimetergroup.easycv.commons.response.dto.user.UserDto;
import com.certimetergroup.easycv.commons.response.dto.user.UserLightDto;
import com.certimetergroup.easycv.userapi.model.User;
import com.certimetergroup.easycv.userapi.model.UserDomainOption;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "userId", source = "id")
    @Mapping(target = "managerId", source = "manager.id")
    @Mapping(target = "employeeIds", source = "employees")
    @Mapping(target = "userDomainOptions", source = "userDomainOptions")
    UserDto toDto(User user);

    @Mapping(target = "username", ignore = true)
    @Mapping(target = "userDomainOptions", ignore = true)
    @Mapping(target = "refreshToken", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "manager", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employees", ignore = true)
    User toEntityFromCreateDto(CreateUserDto userDto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "manager", source = "manager")
    @Mapping(target = "employees", source = "employees")
    @Mapping(target = "refreshToken", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "username", source = "userDto.username")
    @Mapping(target = "firstName", source = "userDto.firstName")
    @Mapping(target = "lastName", source = "userDto.lastName")
    @Mapping(target = "role", source = "userDto.role")
    @Mapping(target = "userDomainOptions", source = "userDto.userDomainOptions")
    @Mapping(target = "email", source = "userDto.email")
    void updateEntityFromDto(@MappingTarget User user, UserDto userDto, User manager, Set<User> employees, Set<UserDomainOption> userDomainOptionSet);

    @Mapping(target = "userId", source = "id")
    UserLightDto toLightDto(User user);

    default Set<Long> usersToIds(Set<User> users) {
        if (users == null || users.isEmpty()) return Collections.emptySet();
        return users.stream().map(User::getId).collect(Collectors.toSet());
    }

    @Mapping(target = "userDomainOptions", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "manager", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employees", ignore = true)
    @Mapping(target = "email", ignore = true)
    void updateEntityFromLightDto(@MappingTarget User user, UserLightDto userLightDto);
}
