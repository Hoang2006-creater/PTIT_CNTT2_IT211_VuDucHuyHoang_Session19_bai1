package com.re.session19_bai1.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class TokenService {
    private final String SECRET_KEY = "superSecretKey";
    // Thời hạn Access Token: 15 phút
    private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.MINUTES.toMillis(15);

    public String generateAccessToken(String username) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + ACCESS_TOKEN_EXPIRATION_MS);
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public static void main(String[] args) throws InterruptedException {
        TokenService service = new TokenService();
        String token = service.generateAccessToken("hoang");
        System.out.println("Token vừa tạo: " + token);

        // Kiểm tra ngay sau khi tạo
        System.out.println("Token hợp lệ ngay sau khi tạo: " + service.validateToken(token));

        // Giả lập chờ 16 phút (960 giây) để token hết hạn
        Thread.sleep(TimeUnit.MINUTES.toMillis(16));
        System.out.println("Token hợp lệ sau 16 phút: " + service.validateToken(token));
    }
}
