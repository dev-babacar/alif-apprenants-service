package net.atos.alif.utils;
import java.security.SecureRandom;
import java.util.Base64;

public class Helper {
    public static String generateRandomID() {
        SecureRandom secureRandom = new SecureRandom();
        Base64.Encoder base64Encoder = Base64.getUrlEncoder();
        byte[] randomBytes = new byte[24];
        secureRandom.nextBytes(randomBytes);
        return base64Encoder.encodeToString(randomBytes);
    }
}
