package PasswordManager;
import java.security.SecureRandom;

class PasswordGenerator {
    private static final String CHAR_SET_01 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String CHAR_SET_02 = "abcdefghijklmnopqrstuvwxyz";
    private static final String CHAR_SET_03 = "0123456789";
    private static final String CHAR_SET_04 = "!@#$%&*";

    public static String generate() {
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder();

       
        for (int i = 0; i < 4; i++) {
            int idx = random.nextInt(CHAR_SET_01.length());
            password.append(CHAR_SET_01.charAt(idx));
        }

       
        for (int i = 0; i < 4; i++) {
            int idx = random.nextInt(CHAR_SET_02.length());
            password.append(CHAR_SET_02.charAt(idx));
        }

       
        for (int i = 0; i < 4; i++) {
            int idx = random.nextInt(CHAR_SET_03.length());
            password.append(CHAR_SET_03.charAt(idx));
        }

       
        for (int i = 0; i < 4; i++) {
            int idx = random.nextInt(CHAR_SET_04.length());
            password.append(CHAR_SET_04.charAt(idx));
        }

        return password.toString();
    }
}
