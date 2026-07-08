package br.com.unipds;

import java.nio.file.Path;

public class Main {

  void main(String[] args) {
    int exitCode = executar(args);
    if (exitCode != 0) {
      System.exit(exitCode);
    }
  }

  int executar(String[] args) {

    boolean modoVerboso = true;

    try {
      var reader = new CLIOptionsReader();
      reader.read(args);

      Path diretorioDosMD = reader.getDiretorioDosMD();
      String formato = reader.getFormato();
      Path arquivoDeSaida = reader.getArquivoDeSaida();
      modoVerboso = reader.isModoVerboso();

      var MarkDownRender = new MDRender();
      var htmls = MarkDownRender.render(diretorioDosMD);

      if ("pdf".equals(formato)) {
        var geradorPDF = new PDFGenerator();
        geradorPDF.generate(htmls, arquivoDeSaida);
      } else if ("epub".equals(formato)) {
        var geradorEpub = new EpubGenerator();
        geradorEpub.generate(htmls, arquivoDeSaida);
      } else {
        throw new IllegalArgumentException("Formato do ebook inválido: " + formato);
      }

      System.out.println("Arquivo gerado com sucesso: " + arquivoDeSaida);
      return 0;

    } catch (Exception ex) {
      System.err.println(ex.getMessage());
      if (modoVerboso) {
        System.err.println();
        ex.printStackTrace();
      }
      return 1;
    }
  }
}