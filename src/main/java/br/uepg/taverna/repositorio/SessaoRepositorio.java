package br.uepg.taverna.repositorio;

import br.uepg.taverna.modelo.Sessao;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/** Define o acesso aos dados das sessoes. */
public interface SessaoRepositorio {
  /**
   * Persiste uma sessao.
   *
   * @param sessao sessao a persistir
   */
  void salvar(Sessao sessao);

  /**
   * Recupera todas as sessoes persistidas.
   *
   * @return sessoes persistidas
   */
  List<Sessao> listar();

  /**
   * Verifica se uma campanha ja possui sessao na data informada.
   *
   * @param idCampanha identificador da campanha
   * @param data data a verificar
   * @return true se ja existir sessao na data
   */
  boolean existePorCampanhaNaData(UUID idCampanha, LocalDate data);
}
