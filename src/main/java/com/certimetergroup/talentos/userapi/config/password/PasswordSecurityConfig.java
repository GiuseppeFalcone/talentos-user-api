package com.certimetergroup.talentos.userapi.config.password;

import com.certimetergroup.talentos.commons.exception.FailureException;
import com.certimetergroup.talentos.commons.enumeration.ResponseEnum;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

@Component
public class PasswordSecurityConfig {
    @Value("${security.password.pepper}")
    private String pepper;

    private static final String ENCODING_ALGORITHM = "HmacSHA256";

    @PostConstruct
    void validatePepper() {
        if (pepper == null || pepper.isBlank()) {
            throw new FailureException(ResponseEnum.PASSWORD_ERROR, "Check password related env");
        }
    }

    @Bean
    public Argon2PasswordEncoder argon2PasswordEncoder() {
        int saltLength = 16;
        int hashLength = 32;
        int parallelism = 2;
        int memoryKb = 65536;
        int iterations = 3;
        return new Argon2PasswordEncoder(saltLength, hashLength, parallelism, memoryKb, iterations);
    }

    @Bean
    public PasswordEncoder passwordEncoder(Argon2PasswordEncoder delegate) {
        return new PasswordEncoder() {
            @Override
            public String encode(CharSequence rawPassword) {
                try {
                    String transformed = hmacPeppering(rawPassword.toString());
                    return delegate.encode(transformed);
                } catch (Exception exception) {
                    throw new FailureException(ResponseEnum.PASSWORD_ERROR);
                }
            }

            @Override
            public boolean matches(CharSequence rawPassword, String encodedPassword) {
                try {
                    String transformed = hmacPeppering(rawPassword.toString());
                    return delegate.matches(transformed, encodedPassword);
                } catch (Exception exception) {
                    throw new FailureException(ResponseEnum.UNAUTHORIZED);
                }
            }

            private String hmacPeppering(String rawPassword) {
                try {
                    Mac mac = Mac.getInstance(ENCODING_ALGORITHM);
                    mac.init(new SecretKeySpec(pepper.getBytes(StandardCharsets.UTF_8), ENCODING_ALGORITHM));
                    byte[] hmac = mac.doFinal(rawPassword.getBytes(StandardCharsets.UTF_8));
                    StringBuilder sb = new StringBuilder(hmac.length * 2);
                    for (byte b : hmac) {
                        sb.append(String.format("%02x", b));
                    }
                    return sb.toString();
                } catch (NoSuchAlgorithmException | InvalidKeyException ex) {
                    throw new FailureException(ResponseEnum.PASSWORD_ERROR, "Error in handling password peppering");
                }
            }
        };
    }
}

