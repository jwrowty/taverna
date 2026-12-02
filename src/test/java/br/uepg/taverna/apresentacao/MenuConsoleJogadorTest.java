package br.uepg.taverna.apresentacao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.uepg.taverna.repositorio.CampanhaRepositorioEmMemoria;
import br.uepg.taverna.servico.CampanhaService;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class MenuConsoleJogadorTest {
  @Test
  void rf03_deveListarCampanhasNumeradasComAdicaoDeJogador() {
    CampanhaService campanhaService =
        new CampanhaService(new CampanhaRepositorioEmMemoria());
    campanhaService.cadastrarCampanha("Zorya", "D&D", "Mestre 1", 3);
    campanhaService.cadastrarCampanha("Astravia", "Daggerheart", "Mestre 2", 3);
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    MenuConsole menu = new MenuConsole(
        new Scanner("3\n2\nLegolas\n0\n"),
        new PrintStream(saida),
        campanhaService);

    menu.executar();

    assertTrue(saida.toString().contains("3 - Adicionar jogador"));
    assertTrue(saida.toString().contains("1 - Astravia - Daggerheart - 0 jogadores"));
    assertTrue(saida.toString().contains("2 - Zorya - D&D - 0 jogadores"));
    assertEquals(List.of("Legolas"),
        campanhaService.listarCampanhas().get(1).getJogadores());
  }

  @Test
  void rf03_deveExibirErroDoServicoAoRecusarInclusao() {
    CampanhaService campanhaService =
        new CampanhaService(new CampanhaRepositorioEmMemoria());
    campanhaService.cadastrarCampanha("Astravia", "Daggerheart", "Mestre", 1);
    campanhaService.adicionarJogador(
        campanhaService.listarCampanhas().get(0).getId(), "Aragorn");
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    MenuConsole menu = new MenuConsole(
        new Scanner("3\n1\nLegolas\n0\n"),
        new PrintStream(saida),
        campanhaService);

    menu.executar();

    assertTrue(saida.toString().contains("Campanha cheia"));
  }

  @Test
  void rf03_deveTratarNumeroInvalidoSemEncerrarMenu() {
    CampanhaService campanhaService =
        new CampanhaService(new CampanhaRepositorioEmMemoria());
    campanhaService.cadastrarCampanha("Astravia", "Daggerheart", "Mestre", 3);
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    MenuConsole menu = new MenuConsole(
        new Scanner("3\ntexto\n3\n2\n0\n"),
        new PrintStream(saida),
        campanhaService);

    menu.executar();

    String texto = saida.toString();
    assertTrue(texto.contains("Numero de campanha invalido"));
    assertTrue(texto.indexOf("1 - Cadastrar campanha")
        < texto.lastIndexOf("1 - Cadastrar campanha"));
  }
}
