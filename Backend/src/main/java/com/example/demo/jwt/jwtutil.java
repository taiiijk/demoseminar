package com.example.demo.jwt;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.*;
import com.nimbusds.jwt.*;

import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class jwtutil {

    private final String SECRET = "mysecretkeymysecretkeymysecretkey";

    public String generateToken(String username) {
        try {
            JWSSigner signer = new MACSigner(SECRET.getBytes());

            JWTClaimsSet claims = new JWTClaimsSet.Builder()
                    .subject(username)
                    .issueTime(new Date())
                    .expirationTime(new Date(System.currentTimeMillis() + 86400000))
                    .build();

            SignedJWT jwt = new SignedJWT(
                    new JWSHeader(JWSAlgorithm.HS256),
                    claims
            );

            jwt.sign(signer);

            return jwt.serialize();

        } catch (Exception e) {
            throw new RuntimeException("Lỗi tạo token");
        }
    }

    public String extractUsername(String token) {
        try {
            SignedJWT jwt = SignedJWT.parse(token);

            JWSVerifier verifier = new MACVerifier(SECRET.getBytes());

            if (!jwt.verify(verifier)) {
                throw new RuntimeException("Token không hợp lệ");
            }

            Date exp = jwt.getJWTClaimsSet().getExpirationTime();
            if (exp.before(new Date())) {
                throw new RuntimeException("Token hết hạn");
            }

            return jwt.getJWTClaimsSet().getSubject();

        } catch (Exception e) {
            throw new RuntimeException("Token lỗi");
        }
    }

    public boolean validateToken(String token) {
        try {
            extractUsername(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

