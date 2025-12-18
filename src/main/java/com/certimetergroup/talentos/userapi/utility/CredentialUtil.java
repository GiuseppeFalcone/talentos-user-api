package com.certimetergroup.talentos.userapi.utility;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CredentialUtil {

    public static String createUsername(String firstName, String lastName) {
        StringBuilder stringBuilder = new StringBuilder();
        return stringBuilder.append(firstName).append(lastName.length()).append(Math.random()).toString().toLowerCase();
    }

    public static String createPassword() {
        return UUID.randomUUID().toString();
    }
}
