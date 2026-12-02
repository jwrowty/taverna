package br.uepg.taverna.servico;

import br.uepg.taverna.modelo.Sessao;

/** Recebe avisos quando uma sessao e agendada para um jogador. */
public interface OuvinteDeSessao {
  /**
   * Notifica que uma sessao foi agendada para um jogador.
   *
   * @param sessao sessao agendada
   * @param jogador jogador avisado
   */
  void sessaoAgendada(Sessao sessao, String jogador);
}
