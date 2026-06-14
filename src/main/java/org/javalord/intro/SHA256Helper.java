package org.javalord.intro;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class SHA256Helper {

    public static String hash(String data) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(data.getBytes(StandardCharsets.UTF_8));

            StringBuffer buffer = new StringBuffer();
            for (byte b : hash) {
                String hexadecimal = Integer.toHexString(0xFF & b);
                if (hexadecimal.length() == 1) buffer.append('0');
                buffer.append(hexadecimal);
            }

            return buffer.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
