package de.dirk.utils.textanalyse.grundwortschatzlangenscheidt;

import de.dirk.utils.textanalyse.Vokabelblock;
import de.dirk.utils.textanalyse.Vokabeleintrag;
import de.dirk.utils.textanalyse.ZeileGrundwortschatzLangenscheidt;

import java.util.List;
import java.util.stream.Collectors;

public class VokabelblockToVokabeleintragMapper {

  public static List<Vokabeleintrag> map(List<Vokabelblock> vokabelblockliste) {
    return vokabelblockliste.stream().map(VokabelblockToVokabeleintragMapper::map).collect(Collectors.toList());
  }

  public static Vokabeleintrag map(Vokabelblock vokabelblock) {

    Vokabeleintrag vokabeleintrag = new Vokabeleintrag();
    boolean beispielsatzFremdspracheGesetzt = false;

    for (ZeileGrundwortschatzLangenscheidt zeile:vokabelblock.getZeileGrundwortschatzFranzoesischListe()) {

      if (zeile.isVokabelzeile()) {
        String[] temp = zeile.getZeile().replace("<Vokabelzeile>", "").split("\\|\\|");
        vokabeleintrag.setVokabelFremdsprache(temp[0].trim());
        vokabeleintrag.setVokabelDeutsch(temp[1].trim());
        continue;
      }
      if (zeile.isKommentarzeile()) {
        vokabeleintrag.setKommentar(zeile.getZeile().trim().replace("<Kommentar>", ""));
        continue;
      }
      if (zeile.isBeispielzeile() && !beispielsatzFremdspracheGesetzt) {
        vokabeleintrag.setBeispielsatzFremdsprache(zeile.getZeile().trim().replace("<Beispielsatz>", ""));
        beispielsatzFremdspracheGesetzt = true;
        continue;
      }
      if (zeile.isBeispielzeile() && beispielsatzFremdspracheGesetzt) {
        vokabeleintrag.setBeispielsatzDeutsch(zeile.getZeile().trim().replace("<Beispielsatz>", ""));
      }


    }
    return vokabeleintrag;
  }

}
