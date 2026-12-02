package br.uepg.taverna.apresentacao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.uepg.taverna.repositorio.CampanhaRepositorioEmMemoria;
import br.uepg.taverna.repositorio.SessaoRepositorioEmMemoria;
import br.uepg.taverna.servico.CampanhaService;
import br.uepg.taverna.servico.SessaoService;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class MenuConsoleSessaoTest {
  @Test
  void rf04_deveAgendarSessaoPelaOpcaoDoMenu() {
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    CampanhaRepositorioEmMemoria campanhaRepositorio = new CampanhaRepositorioEmMemoria();
    CampanhaService campanhaService = new CampanhaService(campanhaRepositorio);
    campanhaService.cadastrarCampanha("Astravia", "Daggerheart", "Mestre", 3);
    campanhaService.adicionarJogador(
        campanhaService.listarCampanhas().get(0).getId(), "Aragorn");
    SessaoRepositorioEmMemoria sessaoRepositorio = new SessaoRepositorioEmMemoria();
    SessaoService sessaoService = new SessaoService(
        campanhaRepositorio,
        sessaoRepositorio,
        Clock.fixed(Instant.parse("2026-12-02T12:00:00Z"), ZoneOffset.UTC));
    sessaoService.adicionarOuvinte(new AvisoConsole(new PrintStream(saida)));
    MenuConsole menu = new MenuConsole(
        new Scanner("4\n1\n03/12/2026 19:00\n0\n"),
        new PrintStream(saida),
        campanhaService,
        sessaoService);

    menu.executar();

    assertEquals(1, sessaoRepositorio.listar().size());
    assertTrue(saida.toString().contains("4 - Agendar sessão"));
    assertTrue(saida.toString().contains(
        "Aviso para Aragorn: sessao agendada para 03/12/2026 19:00"));
  }

  @Test
  void rf04_deveRecusarDataInvalidaSemCriarSessao() {
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    CampanhaRepositorioEmMemoria campanhaRepositorio = new CampanhaRepositorioEmMemoria();
    CampanhaService campanhaService = new CampanhaService(campanhaRepositorio);
    campanhaService.cadastrarCampanha("Astravia", "Daggerheart", "Mestre", 3);
    SessaoRepositorioEmMemoria sessaoRepositorio = new SessaoRepositorioEmMemoria();
    SessaoService sessaoService = new SessaoService(
        campanhaRepositorio,
        sessaoRepositorio,
        Clock.fixed(Instant.parse("2026-12-02T12:00:00Z"), ZoneOffset.UTC));
    MenuConsole menu = new MenuConsole(
        new Scanner("4\n1\n31/02/2027 19:00\n0\n"),
        new PrintStream(saida),
        campanhaService,
        sessaoService);

    menu.executar();

    assertEquals(0, sessaoRepositorio.listar().size());
    assertTrue(saida.toString().contains("Data inválida"));
  }
}
