package com.certimetergroup.talentos.userapi.service;

import com.certimetergroup.talentos.commons.response.authentication.Credential;
import com.certimetergroup.talentos.commons.response.dto.user.CreateUserDto;
import com.certimetergroup.talentos.commons.response.dto.user.UserDto;
import com.certimetergroup.talentos.commons.enumeration.ResponseEnum;
import com.certimetergroup.talentos.commons.enumeration.UserRoleEnum;
import com.certimetergroup.talentos.commons.exception.FailureException;
import com.certimetergroup.talentos.commons.response.dto.user.UserLightDto;
import com.certimetergroup.talentos.userapi.mapper.UserDomainOptionMapper;
import com.certimetergroup.talentos.userapi.mapper.UserMapper;
import com.certimetergroup.talentos.userapi.model.User;
import com.certimetergroup.talentos.userapi.repository.UserRepository;
import com.certimetergroup.talentos.userapi.repository.specification.UserSpecification;
import com.certimetergroup.talentos.userapi.utility.CredentialUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.web.PagedModel;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final UserDomainOptionMapper userDomainOptionMapper;

    @Transactional(readOnly = true)
    public PagedModel<UserLightDto> getUsers(Integer page, Integer pageSize, String searchString,
                                             UserRoleEnum queryRole, Set<Long> domainOptionIds,
                                             Set<Long> queryUserIds, String matchUsername) {
        Pageable paging = PageRequest.of(page - 1, pageSize);

        Specification<User> spec = Specification.unrestricted();
        if (StringUtils.hasText(searchString)) {
            spec = spec.and(UserSpecification.search(searchString));
        }

        if (queryRole != null)
            spec = spec.and(UserSpecification.hasRole(queryRole));

        if (queryUserIds != null && !queryUserIds.isEmpty()) {
            spec = spec.and(UserSpecification.idIn(queryUserIds));
        }

        if (!CollectionUtils.isEmpty(domainOptionIds)) {
            spec = spec.and(UserSpecification.hasDomainOptions(domainOptionIds));
        }

        if (StringUtils.hasText(matchUsername)) {
            spec = spec.and(UserSpecification.usernameEquals(matchUsername));
        }

        Page<User> resultPage = userRepository.findAll(spec, paging);

        return new PagedModel<>(resultPage.map(userMapper::toLightDto));
    }

    @Transactional(readOnly = true)
    public Optional<UserDto> getUser(Long userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        return optionalUser.map(userMapper::toDto);
    }

    private User getUserEntity(Long userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isEmpty())
            throw new FailureException(ResponseEnum.NOT_FOUND);
        return optionalUser.get();
    }

    @Transactional(readOnly = true)
    public Optional<UserLightDto> getUserLightByCredential(Credential credential) {
        Optional<User> optionalUser = userRepository.findByUsername(credential.getUsername());

        if (optionalUser.isEmpty()) {
            return Optional.empty();
        }

        User user = optionalUser.get();

        if (!passwordEncoder.matches(credential.getPassword(), user.getPasswordHash())) {
            return Optional.empty();
        }
        return Optional.of(userMapper.toLightDto(user));
    }

    public Optional<UserLightDto> getUserLightById(Long userId) {
        return userRepository.findById(userId).map(userMapper::toLightDto);
    }

    @Transactional
    public Credential addNewUser(CreateUserDto createUserDto) {
        User createdUser = userMapper.toEntityFromCreateDto(createUserDto);
        String username = CredentialUtil.createUsername(createdUser.getFirstName(), createdUser.getLastName());
        String password = CredentialUtil.createPassword();
        createdUser.setUsername(username);
        createdUser.setPasswordHash(passwordEncoder.encode(password));
        if (createUserDto.getManagerId() != null) {
            userRepository.findById(createUserDto.getManagerId())
                    .ifPresent(createdUser::setManager);
        }
        userRepository.save(createdUser);
        return Credential.builder().username(username).password(password).build();
    }

    @Transactional
    public Optional<UserDto> replaceUserData(Long userId, UserDto userDto) {
        if (!userId.equals(userDto.getUserId()))
            throw new FailureException(ResponseEnum.BAD_REQUEST, "Path user id does not match body user id");
        Optional<User> optionalUser = userRepository.findById(userId);

        if (optionalUser.isEmpty())
            throw new FailureException(ResponseEnum.NOT_FOUND, "No user found with provided id");

        User user = optionalUser.get();
        User manager = this.getUserEntity(userDto.getManagerId());
        Set<User> employees = Set.copyOf(userRepository.findAllById(userDto.getEmployeeIds()));
        userMapper.updateEntityFromDto(user, userDto, manager, employees, userDomainOptionMapper.toEntitySet(userDto.getUserDomainOptions(), user));
        return Optional.of(userMapper.toDto(userRepository.save(user)));
    }

    @Transactional
    public Optional<UserDto> patchUserData(Long userId, UserLightDto userLightDto) {
        if (!userId.equals(userLightDto.getUserId()))
            throw new FailureException(ResponseEnum.BAD_REQUEST, "Path user id does not match body user id");
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isEmpty())
            throw new FailureException(ResponseEnum.NOT_FOUND, "No user found with provided id");
        User user = optionalUser.get();
        userMapper.updateEntityFromLightDto(user, userLightDto);
        return Optional.ofNullable(userMapper.toDto(userRepository.save(user)));
    }

    public void patchUserData(Credential credential) {
        Optional<User> optionalUser = userRepository.findByUsername(credential.getUsername());
        if (optionalUser.isEmpty())
            throw new FailureException(ResponseEnum.NOT_FOUND);
        User user = optionalUser.get();
        user.setPasswordHash(passwordEncoder.encode(credential.getPassword()));
        userRepository.save(user);
    }

    @Transactional
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }
}
