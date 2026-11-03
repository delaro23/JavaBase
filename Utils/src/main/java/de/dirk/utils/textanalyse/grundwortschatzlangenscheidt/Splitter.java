package de.dirk.utils.textanalyse.grundwortschatzlangenscheidt;

import de.dirk.utils.textanalyse.Vokabelblock;
import de.dirk.utils.textanalyse.ZeileGrundwortschatzLangenscheidt;

import java.util.ArrayList;
import java.util.List;

public class Splitter {

  private Splitter() {}

  public static List<Vokabelblock> splitToVokabelbloeckeNeu(List<ZeileGrundwortschatzLangenscheidt> zeileGrundwortschatzFranzoesischList) {
    ArrayList<Vokabelblock> vokabelblockliste = new ArrayList<>();
    Vokabelblock vokabelblock =  new Vokabelblock();
    int i = 0;
    while (i < zeileGrundwortschatzFranzoesischList.size()) {

      ZeileGrundwortschatzLangenscheidt zeileGrundwortschatzFranzoesisch = zeileGrundwortschatzFranzoesischList.get(i);
      if (zeileGrundwortschatzFranzoesisch.isVokabelzeile()) {
        if (i > 0) vokabelblockliste.add(vokabelblock);
        vokabelblock = new Vokabelblock();

      }
      vokabelblock.add(zeileGrundwortschatzFranzoesisch);
      i++;

      if (i == zeileGrundwortschatzFranzoesischList.size()) vokabelblockliste.add(vokabelblock);
    }
    return vokabelblockliste;
  }
}
