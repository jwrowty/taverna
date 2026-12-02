package br.uepg.taverna.apresentacao;

import br.uepg.taverna.modelo.Sessao;
import br.uepg.taverna.servico.OuvinteDeSessao;
import java.io.PrintStream;
import java.time.format.DateTimeFormatter;

/** Exibe no console avisos de sessoes agendadas. */
public class AvisoConsole implements OuvinteDeSessao {
  private static final DateTimeFormatter FORMATO_DATA =
      DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

  private final PrintStream saida;

  /**
   * Cria o ouvinte usando o fluxo de saida informado.
   *
   * @param saida fluxo de saida do aviso
   */
  public AvisoConsole(PrintStream saida) {
    this.saida = saida;
  }

  @Override
  public void sessaoAgendada(Sessao sessao, String jogador) {
    saida.println("Aviso para " + jogador + ": sessao agendada para "
        + sessao.getDataHora().format(FORMATO_DATA));
  }
}
