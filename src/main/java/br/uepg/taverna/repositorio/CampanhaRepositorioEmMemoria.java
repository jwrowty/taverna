package br.uepg.taverna.repositorio;

import br.uepg.taverna.modelo.Campanha;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Armazena campanhas em memória durante a execução. */
public class CampanhaRepositorioEmMemoria implements CampanhaRepositorio {
  private final List<Campanha> campanhas = new ArrayList<>();

  @Override
  public void salvar(Campanha campanha) {
    campanhas.add(campanha);
  }

  @Override
  public List<Campanha> listar() {
    return List.copyOf(campanhas);
  }

  @Override
  public Optional<Campanha> buscarPorId(UUID id) {
    return campanhas.stream()
        .filter(campanha -> campanha.getId().equals(id))
        .findFirst();
  }
}
