package de.dirk.utils.duplikatefinder;

import java.io.Console;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Finder {


  List<VideoFile> _videoDateien = new ArrayList<>();

  public void find(List<String> verzeichnisse) {
    List<Path> alleDateien = new ArrayList<>();
    verzeichnisse.forEach(v -> alleDateien.addAll(getFilesAsList(v)));
    _videoDateien = alleDateien.stream()
        .filter(a -> !Files.isDirectory(a))
        .filter(a -> a.toString()
        .endsWith("mp4"))
        .map(VideoFile::new)
        .toList();
    _videoDateien.forEach(this::checkFile);
  }

  private void checkFile(VideoFile videoFile) {

    for (VideoFile v: _videoDateien) {
      if (videoFile.equals(v)) continue;
      if (videoFile.hasSameVideoId(v)) {
        System.out.println("Identische VideoId");
        System.out.println("Datei 1: " + v.getPfad());
        System.out.println("Datei 2: " + videoFile.getPfad());
        continue;
      }
      if (videoFile.isSimilar(v)) {
        System.out.println("Ähnliche Dateigröße");
        System.out.println("Datei 1: " + v.getPfad());
        System.out.println("Datei 2: " + videoFile.getPfad());
      }
    }
  }

  private static List<Path> getFilesAsList(String verzeichnis) {
    Path startDirectory = Path.of(verzeichnis);
    try (Stream<Path> stream = Files.walk(startDirectory, Integer.MAX_VALUE)) {
      return stream.collect(Collectors.toList());
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
