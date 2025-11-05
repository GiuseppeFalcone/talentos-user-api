package com.certimetergroup.easycv.userapi.service;

import com.certimetergroup.easycv.commons.response.authentication.Credential;
import com.certimetergroup.easycv.userapi.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.RequestScope;

import java.util.Optional;

@Service
@RequestScope
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public Optional<User> authenticate(Credential loginReqData) {
        Optional<User> optionalUser = userService.getUserEntity(loginReqData.getUsername());
        if (optionalUser.isEmpty() || !passwordEncoder.matches(loginReqData.getPassword(), optionalUser.get().getPasswordHash()))
            return Optional.empty();
        return optionalUser;
    }
}
