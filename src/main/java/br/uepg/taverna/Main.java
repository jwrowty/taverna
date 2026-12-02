package br.uepg.taverna;

import br.uepg.taverna.apresentacao.AvisoConsole;
import br.uepg.taverna.apresentacao.MenuConsole;
import br.uepg.taverna.repositorio.CampanhaRepositorioEmMemoria;
import br.uepg.taverna.repositorio.SessaoRepositorioEmMemoria;
import br.uepg.taverna.servico.CampanhaService;
import br.uepg.taverna.servico.SessaoService;
import java.time.Clock;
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
    CampanhaRepositorioEmMemoria campanhaRepositorio = new CampanhaRepositorioEmMemoria();
    CampanhaService campanhaService = new CampanhaService(campanhaRepositorio);
    SessaoService sessaoService = new SessaoService(
        campanhaRepositorio, new SessaoRepositorioEmMemoria(), Clock.systemDefaultZone());
    sessaoService.adicionarOuvinte(new AvisoConsole(System.out));
    MenuConsole menu = new MenuConsole(
        new Scanner(System.in), System.out, campanhaService, sessaoService);
    menu.executar();
  }
}
