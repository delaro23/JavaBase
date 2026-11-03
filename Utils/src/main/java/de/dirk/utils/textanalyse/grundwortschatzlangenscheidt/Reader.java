package de.dirk.utils.textanalyse.grundwortschatzlangenscheidt;

import de.dirk.utils.textanalyse.ZeileGrundwortschatzLangenscheidt;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Reader {

  public static List<ZeileGrundwortschatzLangenscheidt> readFileToZeileGrundwortschatzLangenscheidtList(String filepath) {
    ArrayList<String> zeilen = (ArrayList<String>) getFilecontentAsList(filepath);
    ArrayList<ZeileGrundwortschatzLangenscheidt> returnlist = new ArrayList<>();
    int i = 0;
    for (String zeile:zeilen) {
      i++;
      ZeileGrundwortschatzLangenscheidt zeileGrundwortschatzFranzoesich = new ZeileGrundwortschatzLangenscheidt(zeile);
      if (zeileGrundwortschatzFranzoesich.isZeileOk()) {
        returnlist.add(zeileGrundwortschatzFranzoesich);
      } else {
        System.out.println("Fehler in Zeile: " + i + "  " + zeile);
      }
    }
    return returnlist;
  }

  private static List<String> getFilecontentAsList(String filepath) {
    try {
      return Files.readAllLines(new File(filepath).toPath(), Charset.defaultCharset() );
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
