package com.certimetergroup.talentos.userapi.mapper;

import com.certimetergroup.talentos.commons.response.dto.user.UserDomainOptionDto;
import com.certimetergroup.talentos.userapi.model.User;
import com.certimetergroup.talentos.userapi.model.UserDomainOption;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserDomainOptionMapper {
    UserDomainOptionDto toDto(UserDomainOption userDomainOption);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", source = "user")
    UserDomainOption toEntity(UserDomainOptionDto userDomainOptionDto, User user);

    default Set<UserDomainOptionDto> toDtoSet(Set<UserDomainOption> userDomainOptionSet) {
        return userDomainOptionSet == null || userDomainOptionSet.isEmpty()
                ? Collections.emptySet()
                : userDomainOptionSet.stream().map(this::toDto).collect(Collectors.toSet());
    }

    default Set<UserDomainOption> toEntitySet(Set<UserDomainOptionDto> userDomainOptionDtoSet, User user) {
        if (userDomainOptionDtoSet == null || userDomainOptionDtoSet.isEmpty()) return Collections.emptySet();
        return userDomainOptionDtoSet.stream()
                .map(dto -> toEntity(dto, user))
                .collect(Collectors.toSet());
    }
}
