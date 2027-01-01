package com.sawa.server.utils;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class Password {
    public static String hashPassword(String password) {
        return BCrypt.withDefaults().hashToString(12, password.toCharArray());
    }

    public static boolean verifyPassword(String password, String hashedPassword) {
        BCrypt.Result result = BCrypt.verifyer().verify(password.toCharArray(), hashedPassword);
        return result.verified;
    }

    public static boolean checkPassword(String password) {
        if(password == null || password.length() < 8 || password.length() > 72){
            return false;
        }else if(!password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")){
            return false;
        }

        return true;
    }
}
