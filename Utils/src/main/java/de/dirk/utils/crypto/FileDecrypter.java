package de.dirk.utils.crypto;

import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import java.util.stream.Collectors;

public class FileDecrypter {

    public static void decrypt(File fileIn, File fileOut, String password) throws IOException {

        try (FileInputStream fileInputStream = new FileInputStream(fileIn)) {

            byte[] buffer = new byte[Settings.getBuffersize()];
            Cipher cipher = Settings.getCipher();
            byte[] fileIv = new byte[16];
            fileInputStream.read(fileIv);
            byte[] salt = new byte[16];
            fileInputStream.read(salt);
            cipher.init(Cipher.DECRYPT_MODE, SecretKeyGenerator.getKeyFromPassword(password, salt), new IvParameterSpec(fileIv));

            try (
                    CipherInputStream cipherIn = new CipherInputStream(fileInputStream, cipher);
                    FileOutputStream fileOutputStream = new FileOutputStream(fileOut);
            ) {
                int numberOfBytesRead;
                while ((numberOfBytesRead = cipherIn.read(buffer)) >= 0) {
                    fileOutputStream.write(buffer, 0, numberOfBytesRead);
                }
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeySpecException | NoSuchPaddingException | NoSuchAlgorithmException | InvalidKeyException e) {
            throw new RuntimeException(e);
        }
    }

    public static void decryptDirectory(String quellDir, String zielDir, String password) throws IOException {
        quellDir = quellDir.replace("\\", "/");
        zielDir = zielDir.replace("\\", "/");
        List<Path> alles = Files.walk(Path.of(quellDir)).collect(Collectors.toList());
        for (Path pfad : alles) {
            File f = pfad.toFile();
            if (f.isDirectory()) {
                String newDir = getTarget(f, quellDir, zielDir);
                Files.createDirectories(Path.of(newDir));
            }
        }
        for (Path pfad : alles) {
            File f = pfad.toFile();
            if (f.isFile()) {
                String newFile = getTarget(f, quellDir, zielDir);
                FileDecrypter.decrypt(f, new File(newFile), password);
            }
        }
    }

    private static String getTarget(File f, String quellDir, String zielDir) {
        return  f.getAbsolutePath().replace("\\", "/").replace(quellDir, zielDir).replace(".aes", "");
    }


}
