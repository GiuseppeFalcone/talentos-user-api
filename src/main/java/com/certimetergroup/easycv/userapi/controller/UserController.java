package com.certimetergroup.easycv.userapi.controller;

import com.certimetergroup.easycv.commons.response.authentication.Credential;
import com.certimetergroup.easycv.commons.response.authentication.RefreshToken;
import com.certimetergroup.easycv.commons.response.dto.user.CreateUserDto;
import com.certimetergroup.easycv.commons.enumeration.ResponseEnum;
import com.certimetergroup.easycv.commons.enumeration.UserRoleEnum;
import com.certimetergroup.easycv.commons.response.Response;
import com.certimetergroup.easycv.commons.response.dto.user.UserDto;
import com.certimetergroup.easycv.commons.response.dto.user.UserLightDto;
import com.certimetergroup.easycv.userapi.service.AuthorizationService;
import com.certimetergroup.easycv.userapi.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Validated
@Tag(name = "Users", description = "Operations on user related data")
public class UserController {
    private final UserService userService;
    private final AuthorizationService authorizationService;

    @GetMapping
    public ResponseEntity<Response<PagedModel<UserLightDto>>> getUsers(
            @RequestParam(defaultValue = "1") @Positive(message = "Page must be >= 1") Integer page,
            @RequestParam(defaultValue = "5") @Positive(message = "Page size must be >= 0") Integer pageSize,
            @RequestParam(required = false) String queryUsername,
            @RequestParam(required = false) UserRoleEnum queryRole) {
        authorizationService.checkGetUsers();
        return ResponseEntity.ok().body(
                new Response<>(ResponseEnum.SUCCESS, userService.getUsers(page, pageSize, queryUsername, queryRole)));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Response<UserDto>> getUser(
            @PathVariable @NotNull(message = "User id required") @Positive(message = "User id must be > 0") Long userId) {
        authorizationService.checkGetUser(userId);
        Optional<UserDto> optionalUserDto = userService.getUser(userId);
        return optionalUserDto.map(userDto -> ResponseEntity.ok().body(new Response<>(ResponseEnum.SUCCESS, userDto))).orElseGet(() -> ResponseEntity.status(ResponseEnum.NOT_FOUND.httpStatus).body(new Response<>(ResponseEnum.NOT_FOUND)));
    }

    @PostMapping
    public ResponseEntity<Response<Credential>> createUser(@RequestBody CreateUserDto createUserDto) {
        authorizationService.checkPostAndDelete();
        Credential createdUserCredential = userService.addNewUser(createUserDto);
        return ResponseEntity.ok().body(new Response<>(ResponseEnum.SUCCESS, createdUserCredential));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<Response<UserDto>> replaceUserData(
            @PathVariable @NotNull(message = "User Id must be provided") @Positive(message = "User Id must be > 0") Long userId,
            @RequestBody UserDto userDto) {
        authorizationService.checkPutAndPatch(userId);
        Optional<UserDto> optionalUserDto = userService.replaceUserData(userId, userDto);
        return optionalUserDto.map(dto -> ResponseEntity.ok().body(new Response<>(ResponseEnum.SUCCESS, dto))).orElseGet(() -> ResponseEntity.status(ResponseEnum.NOT_FOUND.httpStatus).body(new Response<>(ResponseEnum.NOT_FOUND)));
    }

    @PatchMapping("/{userId}")
    public ResponseEntity<Response<UserDto>> patchUserData(
            @PathVariable @NotNull(message = "User Id must be provided") @Positive(message = "User Id must be > 0") Long userId,
            @RequestBody UserLightDto userLightDto) {
        authorizationService.checkPutAndPatch(userId);
        Optional<UserDto> optionalUserDto = userService.patchUserData(userId, userLightDto);
        return optionalUserDto.map(dto -> ResponseEntity.ok().body(new Response<>(ResponseEnum.SUCCESS, dto))).orElseGet(() -> ResponseEntity.status(ResponseEnum.NOT_FOUND.httpStatus).body(new Response<>(ResponseEnum.NOT_FOUND)));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Response<Void>> deleteUser(
            @PathVariable @NotNull(message = "User Id must be provided") @Positive(message = "User Id must be > 0") Long userId) {
        authorizationService.checkPostAndDelete();
        userService.deleteUser(userId);
        return ResponseEntity.ok().body(new Response<>(ResponseEnum.SUCCESS));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<Response<UserLightDto>> postUserLogin(@RequestBody Credential credential) {
        Optional<UserLightDto> optionalUserLoginDto = userService.getUserLightByCredential(credential);
        return optionalUserLoginDto.map(dto -> ResponseEntity.ok().body(new Response<>(ResponseEnum.SUCCESS, dto))).orElseGet(() -> ResponseEntity.status(ResponseEnum.FORBIDDEN.httpStatus).body(new Response<>(ResponseEnum.FORBIDDEN)));
    }

    @GetMapping("/auth/{userId}/refresh")
    public ResponseEntity<Response<UserLightDto>> postUserRefresh(
            @PathVariable @NotNull(message = "User Id must be provided") @Positive(message = "User Id must be > 0") Long userId) {
        Optional<UserLightDto> userLightDto = userService.getUserLightById(userId);
        return userLightDto.map(dto -> ResponseEntity.ok().body(new Response<>(ResponseEnum.SUCCESS, dto))).orElseGet(() ->
                ResponseEntity.status(ResponseEnum.NOT_FOUND.httpStatus).body(new Response<>(ResponseEnum.NOT_FOUND)));
    }

    @PatchMapping("/auth/reset")
    public ResponseEntity<Response<Void>> patchResetPassword(
            @RequestBody Credential credential) {
        userService.patchUserData(credential);
        return ResponseEntity.ok().body(new Response<>(ResponseEnum.SUCCESS));
    }
}
