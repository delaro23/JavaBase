package de.dirk.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Zeitstempel {

  public static String getAktuelleZeitAsString() {
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
      return LocalDateTime.now().format(formatter);
  }
}
