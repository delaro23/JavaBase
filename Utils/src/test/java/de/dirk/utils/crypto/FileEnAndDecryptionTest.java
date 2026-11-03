package de.dirk.utils.crypto;

import de.dirk.utils.testhelper.Filehelper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.crypto.NoSuchPaddingException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import org.apache.commons.codec.digest.DigestUtils;

public class FileEnAndDecryptionTest {

    @Test
    public void DateiverschluesselungTest() throws IOException, URISyntaxException, NoSuchAlgorithmException, InvalidKeySpecException, NoSuchPaddingException, InvalidKeyException {
        List<File> liste = Filehelper.getAllFilesFromResource(this.getClass(), "FileEnAndDecryptionTest");

        for (File f:liste) {
            File temp = new File("temp");
            File result = new File("result");
            FileEncrypter.encrypt(f, temp, "Test");
            FileDecrypter.decrypt(temp, result, "Test");
            try (FileInputStream original = new FileInputStream(f); FileInputStream verschluesselt = new FileInputStream(result);) {
                Assertions.assertEquals(DigestUtils.sha256Hex(original), DigestUtils.sha256Hex(verschluesselt));
            }
            temp.delete();
            result.delete();
        }
    }
}
