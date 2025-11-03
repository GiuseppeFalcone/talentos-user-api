package com.certimetergroup.easycv.userapi.utils;

import com.certimetergroup.easycv.commons.enumeration.ResponseEnum;
import com.certimetergroup.easycv.commons.exception.FailureException;

import java.util.UUID;

public class CredentialUtils {
    public static String sanitizeAccessToken(String accessToken) {
        try {
            return accessToken.startsWith("Bearer ") ? accessToken.substring(7).trim() : accessToken.trim();
        } catch (NullPointerException exception) {
            throw new FailureException(ResponseEnum.JWT_NOT_PRESENT, exception);
        }
    }

    public static String createUsername(String firstName, String lastName) {
        StringBuilder stringBuilder = new StringBuilder();
        return stringBuilder.append(firstName).append(lastName.length()).toString().toLowerCase();
    }

    public static String createPassword() {
        return UUID.randomUUID().toString();
    }
}
