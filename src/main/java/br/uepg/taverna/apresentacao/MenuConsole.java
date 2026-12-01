package br.uepg.taverna.apresentacao;

import java.io.PrintStream;
import java.util.Scanner;

/** Menu interativo da aplicacao. */
public class MenuConsole {
  private final Scanner entrada;
  private final PrintStream saida;

  /**
   * Cria o menu com os fluxos de entrada e saida informados.
   *
   * @param entrada fluxo de entrada do menu
   * @param saida fluxo de saida do menu
   */
  public MenuConsole(Scanner entrada, PrintStream saida) {
    this.entrada = entrada;
    this.saida = saida;
  }

  /** Exibe o menu ate que a opcao de sair seja selecionada. */
  public void executar() {
    String opcao;
    do {
      saida.println("0 - Sair");
      if (!entrada.hasNextLine()) {
        return;
      }
      opcao = entrada.nextLine();
    } while (!"0".equals(opcao));
  }
}
