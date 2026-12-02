package br.uepg.taverna.apresentacao;

import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.uepg.taverna.repositorio.CampanhaRepositorioEmMemoria;
import br.uepg.taverna.repositorio.SessaoRepositorioEmMemoria;
import br.uepg.taverna.servico.CampanhaService;
import br.uepg.taverna.servico.SessaoService;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.Clock;
import java.time.Duration;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class MenuConsoleTest {
  @Test
  void deveExibirOpcaoSairQuandoEntradaZero() {
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    CampanhaRepositorioEmMemoria campanhaRepositorio = new CampanhaRepositorioEmMemoria();
    CampanhaService campanhaService = new CampanhaService(campanhaRepositorio);
    SessaoService sessaoService = new SessaoService(
        campanhaRepositorio, new SessaoRepositorioEmMemoria(), Clock.systemDefaultZone());
    MenuConsole menu = new MenuConsole(
        new Scanner("0\n"),
        new PrintStream(saida),
        campanhaService,
        sessaoService);

    assertTimeoutPreemptively(Duration.ofSeconds(1), menu::executar);

    assertTrue(saida.toString().contains("0 - Sair"));
  }
}
