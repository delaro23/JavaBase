package de.dirk.utils.crypto;

import javax.crypto.*;
import java.io.*;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;

public class FileEncrypter
{
    public static void encrypt(File fileIn, File fileOut, String password) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidKeySpecException {
        byte[] buffer = new byte[Settings.getBuffersize()];
        final byte[] salt = generateSalt();
        final SecretKey secretKey = SecretKeyGenerator.getKeyFromPassword(password, salt);
        Cipher cipher = Settings.getCipher();
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] iv = cipher.getIV();
        try (FileInputStream fileInputStream = new FileInputStream(fileIn);
             FileOutputStream fileOutputStream = new FileOutputStream(fileOut);
             CipherOutputStream cipherOut = new CipherOutputStream(fileOutputStream, cipher)

        ) {
            fileOutputStream.write(iv);
            fileOutputStream.write(salt);
            int len ;
            while ((len = fileInputStream.read(buffer, 0, buffer.length)) != -1) {
                cipherOut.write(buffer, 0, len);
            }
        }
    }

    private static byte[] generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return salt;
    }
}

