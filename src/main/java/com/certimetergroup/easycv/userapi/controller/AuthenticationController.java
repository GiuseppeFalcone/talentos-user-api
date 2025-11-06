package com.certimetergroup.easycv.userapi.controller;

import com.certimetergroup.easycv.commons.enumeration.ResponseEnum;
import com.certimetergroup.easycv.commons.response.Response;
import com.certimetergroup.easycv.commons.response.authentication.Credential;
import com.certimetergroup.easycv.commons.response.authentication.AccessAndRefreshTokenPayload;
import com.certimetergroup.easycv.commons.response.authentication.RefreshTokenReq;
import com.certimetergroup.easycv.commons.utility.HttpHeaderUtil;
import com.certimetergroup.easycv.userapi.model.User;
import com.certimetergroup.easycv.userapi.service.AuthenticationService;
import com.certimetergroup.easycv.userapi.service.JwtService;
import com.certimetergroup.easycv.userapi.service.UserService;
import io.jsonwebtoken.Claims;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Validated
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService authenticationService;
    private final JwtService jwtService;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<Response<AccessAndRefreshTokenPayload>> handleLogin(@RequestBody Credential credential) {
        Optional<User> optionalUser = authenticationService.authenticate(credential);

        if (optionalUser.isEmpty())
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new Response<>(ResponseEnum.FORBIDDEN));

        User user = optionalUser.get();
        String[] tokens = jwtService.generateLoginTokens(user.getId().toString(), user.getUsername(), user.getRole().toString());

        if (user.getRefreshToken() == null || !user.getRefreshToken().equals(tokens[1])) {
            userService.updateRefreshToken(user, tokens[1]);
        }

        return ResponseEntity.ok().body(
                new Response<>(ResponseEnum.SUCCESS,
                        AccessAndRefreshTokenPayload.builder()
                                .accessToken(tokens[0])
                                .refreshToken(tokens[1])
                                .build()));
    }

    @PostMapping("/login/refresh")
    public ResponseEntity<Response<AccessAndRefreshTokenPayload>> handleLoginRefresh(
            @RequestBody RefreshTokenReq refreshTokenReq,
            @RequestHeader(value = "Authorization") @NotBlank(message = "Access token in header required") String accessToken) {

        Long userId = Long.decode(jwtService.getClaimFromAccessToken(HttpHeaderUtil.sanitizeAccessToken(accessToken), Claims.SUBJECT, String.class));

        Optional<User> optionalUser = userService.getUserEntity(userId);
        if (optionalUser.isEmpty())
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new Response<>(ResponseEnum.JWT_INCORRECT_CLAIMS));

        Optional<AccessAndRefreshTokenPayload> accessAndRefreshTokenPayload = jwtService.refreshTokens(accessToken, refreshTokenReq.getRefreshToken(), optionalUser.get());

        if (accessAndRefreshTokenPayload.isEmpty())
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new Response<>(ResponseEnum.FORBIDDEN));

        if (!accessAndRefreshTokenPayload.get().getRefreshToken().equals(optionalUser.get().getRefreshToken()))
            userService.updateRefreshToken(optionalUser.get(), accessAndRefreshTokenPayload.get().getRefreshToken());

        return ResponseEntity.ok().body(new Response<>(ResponseEnum.SUCCESS, accessAndRefreshTokenPayload.get()));
    }
}
