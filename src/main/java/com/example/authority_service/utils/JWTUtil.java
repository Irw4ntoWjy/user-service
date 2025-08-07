package com.example.authority_service.utils;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Component
public class JWTUtil {
    public static final int EXPIRATION_LIMIT = 15;

    public static Date expiryDate() {
        Long currentTime = System.currentTimeMillis();
        Long expMilliSeconds = TimeUnit.MINUTES.toMillis(EXPIRATION_LIMIT);

        return new Date(currentTime + expMilliSeconds);
    }

    public static String generateJWTKey(int byteLength) {
        SecureRandom random = new SecureRandom();

        byte[] key = new byte[byteLength];
        random.nextBytes(key);

        return Base64.getEncoder().encodeToString(key);
    }

    public String generateToken(UUID userId, String name) {
        return JWT.create()
                .withSubject(userId.toString())
                .withExpiresAt(expiryDate())
                .withClaim("name", name)
                .sign(Algorithm.HMAC256(generateJWTKey(32)));
    }
}
