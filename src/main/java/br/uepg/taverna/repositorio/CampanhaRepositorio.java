package br.uepg.taverna.repositorio;

import br.uepg.taverna.modelo.Campanha;
import java.util.List;

/** Define o acesso aos dados das campanhas. */
public interface CampanhaRepositorio {
  /**
   * Persiste uma campanha.
   *
   * @param campanha campanha a persistir
   */
  void salvar(Campanha campanha);

  /**
   * Recupera todas as campanhas.
   *
   * @return campanhas persistidas
   */
  List<Campanha> listar();
}
