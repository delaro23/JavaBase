package de.dirk.utils.textanalyse;

public class ZeileGrundwortschatzLangenscheidt {

  String zeile = null;
  public String getZeile() { return zeile; }

  public void setZeile(String zeile) { this.zeile = zeile;
  }

  public boolean isZeileOk() {
    if (!isZeileVokabelBeispielOderKommentar()) return false;
    if (isBeispielUndVokabelInEinerZeile()) return false;
    if (isBeispielUndKommentarInEinerZeile()) return false;
    if (isVokabelUndKomentarInEinerZeile()) return false;
    return true;
  }

  boolean isZeileVokabelBeispielOderKommentar() {
    return (isVokabelzeile() || isKommentarzeile() || isBeispielzeile());
  }

  boolean isBeispielUndVokabelInEinerZeile() {
    return isBeispielzeile() && isVokabelzeile();
  }

  boolean isBeispielUndKommentarInEinerZeile() {
    return isBeispielzeile() && isKommentarzeile();
  }

  boolean isVokabelUndKomentarInEinerZeile() {
    return isVokabelzeile() && isKommentarzeile();
  }

  public ZeileGrundwortschatzLangenscheidt(String zeile) {
    this.zeile = zeile;
  }

  public boolean isVokabelzeile() {
    return zeile.contains("||");
  }

  public boolean isKommentarzeile() {
    return zeile.contains("<Kommentar>");
  }
  public boolean isBeispielzeile() {
    return zeile.startsWith("<Beispielsatz>") ;
  }
}
