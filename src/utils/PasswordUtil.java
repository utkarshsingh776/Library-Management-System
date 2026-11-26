package utils;

import java.security.SecureRandom;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;


public class PasswordUtil {

    private static final int ITERATIONS = 600000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private static byte[] generateSalt() {

        SecureRandom random = new SecureRandom();

        byte[] salt = new byte[SALT_LENGTH];

        random.nextBytes(salt);

        return salt;
    }

    public static String hashPassword(String password) {

        byte[] salt = generateSalt();

        PBEKeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            ITERATIONS,
            KEY_LENGTH
        );

        try {

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            String saltString = Base64.getEncoder().encodeToString(salt);

            String hashString = Base64.getEncoder().encodeToString(hash);

            return saltString + ":" + hashString;

        } catch (GeneralSecurityException e) {

            throw new IllegalStateException("Password hashing failed.", e);

        } finally {

            spec.clearPassword();

        }
    }
    public static boolean verifyPassword(String password, String storedPasswordHash) {
        String[] parts = storedPasswordHash.split(":");
        byte[] salt = Base64.getDecoder().decode(parts[0]);
        byte[] originalHash = Base64.getDecoder().decode(parts[1]);

        PBEKeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            ITERATIONS,
            KEY_LENGTH
        );
        byte[] newHash;
        try {

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            newHash = factory.generateSecret(spec).getEncoded();

        } catch (GeneralSecurityException e) {

            throw new IllegalStateException("Password verification failed.", e);

        } finally {

            spec.clearPassword();

        }
        return MessageDigest.isEqual(originalHash, newHash);

    }
}