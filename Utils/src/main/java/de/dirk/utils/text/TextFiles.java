package de.dirk.utils.text;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TextFiles {
  public static void writeStringListToFile(List<String> stringListe, String filepath) {
      try {
        Files.write(Path.of(filepath), stringListe);
      }
      catch(IOException ex){
        ex.printStackTrace();
      }

  }
}
