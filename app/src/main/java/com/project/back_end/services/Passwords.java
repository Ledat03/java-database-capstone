package com.project.back_end.services;
import java.security.*;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
public final class Passwords {
    private Passwords() {}
    private static byte[] derive(String password, byte[] salt) {
        try { return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
            .generateSecret(new PBEKeySpec(password.toCharArray(), salt, 120000, 256)).getEncoded(); }
        catch (GeneralSecurityException e) { throw new IllegalStateException(e); }
    }
    public static String hash(String password) {
        byte[] salt = new byte[16]; new SecureRandom().nextBytes(salt);
        return "pbkdf2:" + Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(derive(password, salt));
    }
    public static boolean matches(String password, String hash) {
        if (password == null || hash == null) return false;
        try {
            String[] p = hash.split(":");
            return p.length == 3 && p[0].equals("pbkdf2") && MessageDigest.isEqual(
                derive(password, Base64.getDecoder().decode(p[1])), Base64.getDecoder().decode(p[2]));
        } catch (IllegalArgumentException e) { return false; }
    }
}
