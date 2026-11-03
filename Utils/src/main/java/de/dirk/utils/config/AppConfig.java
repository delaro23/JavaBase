package de.dirk.utils.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

public class AppConfig {
  private static final AppConfig INSTANCE = new AppConfig();

  private String umgebung;
  private String verzeichnisseBestandsrezepte;

  private AppConfig() {
    loadConfig();
  }

  public static AppConfig getInstance() {
    return INSTANCE;
  }

  private void loadConfig() {
    Properties prop = new Properties();
    try (FileInputStream fis = new FileInputStream("config.properties")) {
      prop.load(fis);
      this.umgebung = prop.getProperty("umgebung");
      this.verzeichnisseBestandsrezepte = prop.getProperty("verzeichnisseBestandsrezepte");
    } catch (IOException e) {
      throw new RuntimeException("Konnte Konfiguration nicht laden: " + e.getMessage(), e);
    }
  }

  public String getUmgebung() {
    return umgebung;
  }

  public List<Path> getVerzeichnisseBestandsrezepte() {
    String[] pfade = verzeichnisseBestandsrezepte.split("\\Q||\\E");
    return Arrays.stream(pfade)
        .map(p -> p.replaceAll("^\"|\"$", ""))
        .map(Path::of)
        .toList();
  }

}

