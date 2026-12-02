package br.uepg.taverna.repositorio;

import br.uepg.taverna.modelo.Sessao;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/** Armazena sessoes em memoria durante a execucao. */
public class SessaoRepositorioEmMemoria implements SessaoRepositorio {
  private final Map<UUID, Sessao> sessoes = new LinkedHashMap<>();
  private final Set<ChaveData> datasAgendadas = new HashSet<>();

  @Override
  public void salvar(Sessao sessao) {
    sessoes.put(sessao.getId(), sessao);
    datasAgendadas.add(new ChaveData(sessao.getIdCampanha(), sessao.getDataHora().toLocalDate()));
  }

  @Override
  public List<Sessao> listar() {
    return List.copyOf(sessoes.values());
  }

  @Override
  public boolean existePorCampanhaNaData(UUID idCampanha, LocalDate data) {
    return datasAgendadas.contains(new ChaveData(idCampanha, data));
  }

  private record ChaveData(UUID idCampanha, LocalDate data) {}
}
