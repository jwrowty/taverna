package br.uepg.taverna;

import br.uepg.taverna.apresentacao.MenuConsole;
import br.uepg.taverna.repositorio.CampanhaRepositorioEmMemoria;
import br.uepg.taverna.servico.CampanhaService;
import java.util.Scanner;

/** Ponto de entrada da aplicacao Taverna. */
public class Main {
  private Main() {}

  /**
   * Inicia o menu de console.
   *
   * @param args argumentos da linha de comando
   */
  public static void main(String[] args) {
    CampanhaService campanhaService =
        new CampanhaService(new CampanhaRepositorioEmMemoria());
    MenuConsole menu = new MenuConsole(new Scanner(System.in), System.out, campanhaService);
    menu.executar();
  }
}
