package de.dirk.utils.textanalyse;

import java.util.ArrayList;
import java.util.List;

public class Vokabelblock {

  public Vokabelblock() {
    this.zeileGrundwortschatzFranzoesischListe = new ArrayList<>();
  }

  public List<ZeileGrundwortschatzLangenscheidt> getZeileGrundwortschatzFranzoesischListe() {
    return zeileGrundwortschatzFranzoesischListe;
  }

  public void add(ZeileGrundwortschatzLangenscheidt zeileGrundwortschatzFranzoesisch) {
    this.zeileGrundwortschatzFranzoesischListe.add(zeileGrundwortschatzFranzoesisch);
  }

  private List<ZeileGrundwortschatzLangenscheidt> zeileGrundwortschatzFranzoesischListe;

}
