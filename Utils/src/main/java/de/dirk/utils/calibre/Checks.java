package de.dirk.utils.calibre;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.time.Duration;

public class Checks {
  public static void checkIfMobiFileIsOlder(Path dir) {
    if (dir == null || !Files.exists(dir) || !Files.isDirectory(dir)) {
      return;
    }

    Path epubFile = null;
    Path mobiFile = null;

    // DirectoryStream liest den Verzeichnisinhalt ressourcenschonend ein
    try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
      for (Path entry : stream) {
        if (Files.isDirectory(entry)) {
          // Rekursiver Aufruf für Unterverzeichnisse
          checkIfMobiFileIsOlder(entry);
        } else if (Files.isRegularFile(entry)) {
          String filename = entry.getFileName().toString().toLowerCase();
          if (filename.endsWith(".epub") && epubFile == null) {
            epubFile = entry;
          } else if (filename.endsWith(".mobi") && mobiFile == null) {
            mobiFile = entry;
          }
        }
      }
    } catch (IOException e) {
      System.err.println("Fehler beim Lesen von Verzeichnis " + dir + ": " + e.getMessage());
      return;
    }

    // Prüfung für das aktuelle Verzeichnis ausführen
    if (epubFile != null && mobiFile != null) {
      try {
        FileTime epubTime = Files.getLastModifiedTime(epubFile);
        FileTime mobiTime = Files.getLastModifiedTime(mobiFile);

        //FileTime epubTime = (FileTime) Files.getAttribute(epubFile, "creationTime");
        //FileTime mobiTime = (FileTime) Files.getAttribute(mobiFile, "creationTime");
        //System.out.println(epubTime);
        //System.out.println(mobiTime);
        // Wenn MOBI älter als EPUB ist (mobiTime < epubTime)
        boolean isMobiAtLeast10SecOlder = Duration.between(mobiTime.toInstant(), epubTime.toInstant()).getSeconds() >= 600;
        if (mobiTime.compareTo(epubTime) < 0 && isMobiAtLeast10SecOlder) {
          System.out.println(dir.toAbsolutePath());
          //System.out.println(mobiTime);
          //System.out.println(epubTime);

        }
      } catch (IOException e) {
        System.err.println("Fehler beim Abrufen des Zeitstempels in " + dir + ": " + e.getMessage());
      }
    }
  }

  public static void main(String[] args) {
    Path startDir = Path.of("D:\\Calibre\\Calibre-Bibliothek"); // Pfad hier anpassen
    checkIfMobiFileIsOlder(startDir);
  }
}
