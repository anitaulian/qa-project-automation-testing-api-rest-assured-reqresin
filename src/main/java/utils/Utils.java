package utils;

import java.util.UUID;


public class Utils {

    // 🔹 Generate random username
    public static String generateRandomUsername() {
        // Format: user-anita-XXXXXX
        return "user-anita-" + UUID.randomUUID().toString().substring(0, 6);
    }

    // 🔹 Generate random email
    public static String generateRandomEmail() {
        // Format: anita_xxxxxx@example.com
        return "anita_" + UUID.randomUUID().toString().substring(0, 6) + "@example.com";
    }

    // 🔹 Generate random password
    public static String generateRandomPassword() {
        // Format: PwdAnita_xxxxxx
        return "PassAnita_" + UUID.randomUUID().toString().substring(0, 6);
    }
}

