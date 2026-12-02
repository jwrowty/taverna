package br.uepg.taverna.apresentacao;

import static org.junit.jupiter.api.Assertions.assertTrue;

import br.uepg.taverna.repositorio.CampanhaRepositorioEmMemoria;
import br.uepg.taverna.repositorio.SessaoRepositorioEmMemoria;
import br.uepg.taverna.servico.CampanhaService;
import br.uepg.taverna.servico.SessaoService;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.Clock;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class MenuConsoleCampanhaTest {
  @Test
  void rf02_deveMostrarOpcoesComListaVazia() {
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    CampanhaRepositorioEmMemoria campanhaRepositorio = new CampanhaRepositorioEmMemoria();
    CampanhaService campanhaService = new CampanhaService(campanhaRepositorio);
    SessaoService sessaoService = new SessaoService(
        campanhaRepositorio, new SessaoRepositorioEmMemoria(), Clock.systemDefaultZone());
    MenuConsole menu = new MenuConsole(
        new Scanner("2\n0\n"),
        new PrintStream(saida),
        campanhaService,
        sessaoService);

    menu.executar();

    String texto = saida.toString();
    assertTrue(texto.contains("1 - Cadastrar campanha"));
    assertTrue(texto.contains("2 - Listar campanhas"));
    assertTrue(texto.contains("Nenhuma campanha cadastrada"));
  }

  @Test
  void rf01_deveCadastrarCampanhaComZeroJogadores() {
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    CampanhaRepositorioEmMemoria campanhaRepositorio = new CampanhaRepositorioEmMemoria();
    CampanhaService campanhaService = new CampanhaService(campanhaRepositorio);
    SessaoService sessaoService = new SessaoService(
        campanhaRepositorio, new SessaoRepositorioEmMemoria(), Clock.systemDefaultZone());
    MenuConsole menu = new MenuConsole(
        new Scanner("1\nAstravia\nDaggerheart\nJhony\n5\n2\n0\n"),
        new PrintStream(saida),
        campanhaService,
        sessaoService);

    menu.executar();

    assertTrue(saida.toString().contains("Astravia - Daggerheart - 0 jogadores"));
  }
}
