package services;

import java.security.SecureRandom;
import java.util.*;

public class PasswordGenerator {
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL = "!@#$%^&*()-_=+[]{}|;:,.<>?";
    private static final String[] WORDS = {"sun", "moon", "star", "cloud", "river", "mountain",
            "forest", "ocean", "desert", "valley", "flower", "tree"};

    private static final SecureRandom random = new SecureRandom();

    public static String generateHardPassword(int length) {
        if (length < 6) length = 12;

        StringBuilder password = new StringBuilder();
        String allChars = UPPERCASE + LOWERCASE + DIGITS + SPECIAL;

        password.append(UPPERCASE.charAt(random.nextInt(UPPERCASE.length())));
        password.append(LOWERCASE.charAt(random.nextInt(LOWERCASE.length())));
        password.append(DIGITS.charAt(random.nextInt(DIGITS.length())));
        password.append(SPECIAL.charAt(random.nextInt(SPECIAL.length())));

        for (int i = 4; i < length; i++) {
            password.append(allChars.charAt(random.nextInt(allChars.length())));
        }

        char[] passwordArray = password.toString().toCharArray();
        for (int i = 0; i < passwordArray.length; i++) {
            int randomIndex = random.nextInt(passwordArray.length);
            char temp = passwordArray[i];
            passwordArray[i] = passwordArray[randomIndex];
            passwordArray[randomIndex] = temp;
        }

        return new String(passwordArray);
    }

    public static String generateMemorablePassword(int length) {
        if (length < 6) length = 12;

        StringBuilder password = new StringBuilder();
        while (password.length() < length) {
            String word = WORDS[random.nextInt(WORDS.length)];
            if (password.length() + word.length() + 1 <= length || password.length() == 0) {
                if (password.length() > 0) {
                    password.append(random.nextInt(10));
                }
                password.append(word);
            }
        }

        if (password.length() > length) {
            password.setLength(length);
        }

        char firstChar = password.charAt(0);
        password.setCharAt(0, Character.toUpperCase(firstChar));

        return password.toString();
    }

    public static String generateBase64Password(int length) {
        if (length < 6) length = 16;

        byte[] randomBytes = new byte[length];
        random.nextBytes(randomBytes);
        String base64 = Base64.getEncoder().encodeToString(randomBytes);

        return base64.substring(0, Math.min(length, base64.length()));
    }
}