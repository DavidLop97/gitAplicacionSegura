package com.ista.springboot.app.service;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;

public class AesEncryptionService {
    private final SecretKey secretKey;

    public AesEncryptionService() throws Exception {
        this.secretKey = KeyGenerator.getInstance("AES").generateKey();
    }

    public String encrypt(String plainText) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encrypted = cipher.doFinal(plainText.getBytes());
        String encryptedBase64 = Base64.getUrlEncoder().encodeToString(encrypted);
        System.out.println("Encrypted (URL-Safe): " + encryptedBase64); 
        return encryptedBase64;
    }

    public String decrypt(String encryptedText) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        System.out.println("Received for decrypt: " + encryptedText); 
        byte[] decoded = Base64.getUrlDecoder().decode(encryptedText);
        byte[] decrypted = cipher.doFinal(decoded);
        return new String(decrypted);
    }
}