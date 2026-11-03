package de.dirk.utils.textanalyse.grundwortschatzlangenscheidt;

import de.dirk.utils.textanalyse.Vokabeleintrag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Exporter {

  private static final Logger LOGGER = LoggerFactory.getLogger(Exporter.class);
  private Exporter() {}
  private static final String TAB_SEPARATOR = "\t";
  private static final String DOPPELTER_ZEILENUMBRUCH = "<br /><br />";

  public static void exportFuerAnki(List<Vokabeleintrag> vokabelliste, String filepath) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filepath, true))){
      for (Vokabeleintrag v:vokabelliste
           ) {
        writer.write(v.getVokabelFremdsprache() + DOPPELTER_ZEILENUMBRUCH + v.getBeispielsatzFremdsprache()
                 + TAB_SEPARATOR + v.getVokabelDeutsch() + DOPPELTER_ZEILENUMBRUCH + v.getBeispielsatzDeutsch() + (v.getKommentar() != null ? DOPPELTER_ZEILENUMBRUCH + v.getKommentar() : ""));
        writer.newLine();
      }
    }
    catch(IOException ex){
      ex.printStackTrace();
    }

  }

  public static void exportFuerMemorion(List<Vokabeleintrag> vokabelliste, String filepath) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filepath, false))){
      for (Vokabeleintrag v:vokabelliste
      ) {
        writer.write(cleanForMemorionExport(v.getVokabelFremdsprache()) + ";"
            + cleanForMemorionExport(v.getVokabelDeutsch()) + ";"
            + cleanForMemorionExport(v.getBeispielsatzFremdsprache()) + ";"
            + cleanForMemorionExport(v.getBeispielsatzDeutsch()) +  ";"
            + cleanForMemorionExport((v.getKommentar() != null ? v.getKommentar() : "")));
        writer.newLine();
      }
    }
    catch(IOException ex){
      ex.printStackTrace();
    }

  }

  private static String cleanForMemorionExport(String s) {
    return s == null ? "" : s.replaceAll(";", "");
  }
}
