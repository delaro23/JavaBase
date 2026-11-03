package de.dirk.utils.config;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class Filereader {

  public static List<String> liesTextDateiNebenJar(String modulpfad, String dateiName) throws IOException, URISyntaxException {
    Path lebensmittelPath;
    List<String> zeilen;

    if (Files.exists(Path.of(dateiName))) {
      lebensmittelPath = Path.of(dateiName);
    } else {
      lebensmittelPath = Path.of(modulpfad, dateiName);
    }
    try (InputStream in = Files.newInputStream(lebensmittelPath)) {
      zeilen = Arrays.stream(readLines(in)).toList();
    }
    return zeilen;
  }

  static String[] readLines(InputStream in) throws IOException {
    try (BufferedReader br = new BufferedReader(
        new InputStreamReader(in, StandardCharsets.UTF_8))) {
      return br.lines().toArray(String[]::new);
    }
  }
}
