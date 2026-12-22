package com.parkingsystem.common.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;

public final class TokenHashUtil {
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final int TOKEN_BYTE_LENGTH = 32;

    private TokenHashUtil() {
    }

    public static String generateRawToken() {
        //Tạo mảng byte có độ dài 32 byte
        byte[] tokenBytes = new byte[TOKEN_BYTE_LENGTH];
        // Đổ đầy mảng byte
        SECURE_RANDOM.nextBytes(tokenBytes);
        // Tiến hành mã hóa mảng byte sang hệ 64 ký tự và chuyển thành chuỗi
        return Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
    }

    public static String hashToken(String rawToken) {
        
        try{
            // 1. Khởi tạo bộ máy băm sử dụng thuật toán SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            //2. CHuyển chuỗi raw thành bảng byte r đưa vào máy băm
            byte[] hashBytes = digest.digest(rawToken.getBytes(StandardCharsets.UTF_8));
            //Chuyển mảng 32 byte thành chuỗi hex
            return HexFormat.of().formatHex(hashBytes);
        }catch(NoSuchAlgorithmException e){
            throw new IllegalStateException("Không tìm thấy thuật toán SHA-256", e);
        }
    }
}
