package de.dirk.utils.testhelper;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class Filehelper {

    public static List<File> getAllFilesFromResource(Class clazz, String folder)
            throws URISyntaxException, IOException {

        ClassLoader classLoader = clazz.getClassLoader();
        URL resource = classLoader.getResource(folder);

        return Files.walk(Path.of(resource.toURI()))
                .filter(Files::isRegularFile)
                .map(Path::toFile)
                .collect(Collectors.toList());
    }

    public static List<File> getAllFilesFromResource(Class clazz)
            throws URISyntaxException, IOException {
        return getAllFilesFromResource(clazz, "");
    }
    
    public static URL getResourceFolder(Class clazz) {
        return getResourceFolder(clazz, "");
    }

    public static URL getResourceFolder(Class clazz, String folder) {

        ClassLoader classLoader = clazz.getClassLoader();
        URL resource = classLoader.getResource(folder);

        return resource;
    }
}
