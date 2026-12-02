package br.uepg.taverna.apresentacao;

import static org.junit.jupiter.api.Assertions.assertTrue;

import br.uepg.taverna.repositorio.CampanhaRepositorioEmMemoria;
import br.uepg.taverna.servico.CampanhaService;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class MenuConsoleCampanhaTest {
  @Test
  void rf02_deveMostrarOpcoesComListaVazia() {
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    CampanhaService campanhaService =
        new CampanhaService(new CampanhaRepositorioEmMemoria());
    MenuConsole menu = new MenuConsole(
        new Scanner("2\n0\n"),
        new PrintStream(saida),
        campanhaService);

    menu.executar();

    String texto = saida.toString();
    assertTrue(texto.contains("1 - Cadastrar campanha"));
    assertTrue(texto.contains("2 - Listar campanhas"));
    assertTrue(texto.contains("Nenhuma campanha cadastrada"));
  }

  @Test
  void rf01_deveCadastrarCampanhaComZeroJogadores() {
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    CampanhaService campanhaService =
        new CampanhaService(new CampanhaRepositorioEmMemoria());
    MenuConsole menu = new MenuConsole(
        new Scanner("1\nAstravia\nDaggerheart\nJhony\n5\n2\n0\n"),
        new PrintStream(saida),
        campanhaService);

    menu.executar();

    assertTrue(saida.toString().contains("Astravia - Daggerheart - 0 jogadores"));
  }
}
