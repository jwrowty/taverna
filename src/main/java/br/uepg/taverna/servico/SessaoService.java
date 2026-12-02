package br.uepg.taverna.servico;

import br.uepg.taverna.modelo.Campanha;
import br.uepg.taverna.modelo.Sessao;
import br.uepg.taverna.repositorio.CampanhaRepositorio;
import br.uepg.taverna.repositorio.SessaoRepositorio;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Implementa as regras de agendamento de sessoes. */
public class SessaoService {
  private final CampanhaRepositorio campanhaRepositorio;
  private final SessaoRepositorio sessaoRepositorio;
  private final Clock relogio;
  private final List<OuvinteDeSessao> ouvintes = new ArrayList<>();

  /**
   * Cria o servico usando os repositorios e o relogio informados.
   *
   * @param campanhaRepositorio repositorio de campanhas
   * @param sessaoRepositorio repositorio de sessoes
   * @param relogio relogio usado para validar o horario atual
   */
  public SessaoService(
      CampanhaRepositorio campanhaRepositorio,
      SessaoRepositorio sessaoRepositorio,
      Clock relogio) {
    this.campanhaRepositorio = campanhaRepositorio;
    this.sessaoRepositorio = sessaoRepositorio;
    this.relogio = relogio;
  }

  /**
   * Registra um ouvinte para receber avisos de sessoes agendadas.
   *
   * @param ouvinte ouvinte a registrar
   */
  public void adicionarOuvinte(OuvinteDeSessao ouvinte) {
    if (!ouvintes.contains(ouvinte)) {
      ouvintes.add(ouvinte);
    }
  }

  /**
   * Agenda uma sessao futura e avisa cada jogador da campanha.
   *
   * @param idCampanha identificador da campanha
   * @param dataHora data e hora da sessao
   */
  public void agendar(UUID idCampanha, LocalDateTime dataHora) {
    final Campanha campanha = campanhaRepositorio.buscarPorId(idCampanha)
        .orElseThrow(() -> new IllegalArgumentException("Campanha não encontrada"));

    if (!dataHora.isAfter(LocalDateTime.now(relogio))) {
      throw new IllegalArgumentException("A sessão precisa ser no futuro");
    }
    if (sessaoRepositorio.existePorCampanhaNaData(idCampanha, dataHora.toLocalDate())) {
      throw new IllegalArgumentException("Já existe sessão neste dia");
    }

    Sessao sessao = new Sessao(idCampanha, dataHora);
    sessaoRepositorio.salvar(sessao);
    for (String jogador : campanha.getJogadores()) {
      for (OuvinteDeSessao ouvinte : ouvintes) {
        ouvinte.sessaoAgendada(sessao, jogador);
      }
    }
  }
}
