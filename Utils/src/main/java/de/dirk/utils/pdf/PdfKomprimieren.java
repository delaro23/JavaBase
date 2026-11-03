package de.dirk.utils.pdf;


import de.dirk.utils.pdf.shrink.ShrinkPDF;

import java.io.IOException;

public class PdfKomprimieren {

  private PdfKomprimieren() {}

  public static void komprimieren(String sourcefile, String compressedFile, double quality) {

    if (quality < 0 || quality > 1) throw new IllegalArgumentException("Die Angabe für die Qualität muss zwischen 0 und 1 liegen");

    String[] args = {sourcefile, compressedFile, "-q", Double.toString(quality)};
    ShrinkPDF.main(args);
  }
}
