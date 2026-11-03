package de.dirk.utils;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class Delay {

  public static void delay(long min, long max) {
    try {
      long milliseconds = ThreadLocalRandom.current().nextLong(min * 1000, (max + 1) * 1000);
      TimeUnit.MILLISECONDS.sleep(milliseconds);
    } catch (InterruptedException e) {
      // Den Interrupt-Status wiederherstellen
      Thread.currentThread().interrupt();
    }
  }
}
