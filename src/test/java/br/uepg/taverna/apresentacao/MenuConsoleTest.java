package br.uepg.taverna.apresentacao;

import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.Duration;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class MenuConsoleTest {
  @Test
  void deveMostrarOpcaoSairEEscanearEntradaZero() {
    ByteArrayOutputStream saida = new ByteArrayOutputStream();
    MenuConsole menu = new MenuConsole(
        new Scanner("0\n"),
        new PrintStream(saida));

    assertTimeoutPreemptively(Duration.ofSeconds(1), menu::executar);

    assertTrue(saida.toString().contains("0 - Sair"));
  }
}
