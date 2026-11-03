package de.dirk.utils.docker;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DockerRunner {
  public static void runDockerCommand(String dockerCommand) {
    try {
      // Befehl an Leerzeichen aufteilen (Beispiel: "docker run hello-world" -> ["docker", "run", "hello-world"])
      String[] commandArray = dockerCommand.trim().split("\\s+");
      ProcessBuilder processBuilder = new ProcessBuilder(commandArray);

      Process process = processBuilder.start();

      // Ausgabe des Prozesses lesen
      BufferedReader reader = new BufferedReader(
          new InputStreamReader(process.getInputStream()));
      String line;
      while ((line = reader.readLine()) != null) {
        System.out.println(line);
      }

      // Fehlerausgabe lesen
      BufferedReader errorReader = new BufferedReader(
          new InputStreamReader(process.getErrorStream()));
      while ((line = errorReader.readLine()) != null) {
        System.err.println(line);
      }

      int exitCode = process.waitFor();
      System.out.println("Exit Code: " + exitCode);
    } catch (IOException | InterruptedException e) {
      e.printStackTrace();
    }
  }
}