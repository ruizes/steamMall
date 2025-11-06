package com.example.steam.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * BCrypt密码加密工具类
 * 双重加盐加密，提升密码安全性
 * @author: Suyeq
 * @date: 2023-10-01
 */
public class BCryptPassUtil {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * 密码加密
     * @param password 原始密码
     * @return 加密后的密码
     */
    public static String encodePassword(String password) {
        // BCrypt自动生成盐并加密
        return encoder.encode(password);
    }

    /**
     * 密码验证
     * @param rawPassword 原始密码
     * @param encodedPassword 加密后的密码
     * @return 是否匹配
     */
    public static boolean matches(String rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }

    /**
     * 密码强度校验
     * @param password 原始密码
     * @return 是否符合强度要求
     */
    public static boolean isStrongPassword(String password) {
        // 密码强度要求：至少8位，包含大小写字母、数字和特殊字符
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
        return password.matches(regex);
    }
}