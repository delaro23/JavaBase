package de.dirk.utils.textanalyse;

import de.dirk.utils.textanalyse.grundwortschatzlangenscheidt.Exporter;
import de.dirk.utils.textanalyse.grundwortschatzlangenscheidt.Reader;
import de.dirk.utils.textanalyse.grundwortschatzlangenscheidt.Splitter;
import de.dirk.utils.textanalyse.grundwortschatzlangenscheidt.VokabelblockToVokabeleintragMapper;

import java.util.List;

public class GrundwortschatzLangenscheidt {
  //private static final String filepath = "D:\\Dirk\\Privat\\GitRepos\\Wortschaetze\\Franzoesisch\\Grundwortschatz Franzoesisch - Langenscheidt.txt";
  //private static final String filepath = "D:\\Dirk\\Privat\\GitRepos\\Wortschaetze\\Franzoesisch\\Grund- und Aufbauwortschatz Franzoesisch - Langenscheidt.txt";
  //private static final String filepath = "D:\\Dirk\\Privat\\GitRepos\\Wortschaetze\\Englisch\\Grundwortschatz Englisch - Langenscheidt.txt";
  private static final String filepath = "D:\\Dirk\\Privat\\GitRepos\\Wortschaetze\\Franzoesisch\\Unregelmäßige Verben.txt";

  public static void main(String[] args) {

    List<ZeileGrundwortschatzLangenscheidt> zeilenliste = Reader.readFileToZeileGrundwortschatzLangenscheidtList(filepath);
    List<Vokabelblock> vokabelblockListe = Splitter.splitToVokabelbloeckeNeu(zeilenliste);
    List<Vokabeleintrag> vokabeleintragsListe = VokabelblockToVokabeleintragMapper.map(vokabelblockListe);
    Exporter.exportFuerMemorion(vokabeleintragsListe, "d:\\ttt.txt");
  }





}
