package br.uepg.taverna.servico;

import br.uepg.taverna.modelo.Campanha;
import br.uepg.taverna.repositorio.CampanhaRepositorio;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/** Implementa as regras de cadastro, consulta e adição de jogadores às campanhas. */
public class CampanhaService {
  private final CampanhaRepositorio campanhaRepositorio;

  /**
   * Cria o serviço usando a interface do repositório.
   *
   * @param campanhaRepositorio repositório de campanhas
   */
  public CampanhaService(CampanhaRepositorio campanhaRepositorio) {
    this.campanhaRepositorio = campanhaRepositorio;
  }

  /**
   * Cadastra uma campanha após validar seus dados.
   *
   * @param nome nome da campanha
   * @param sistema sistema de RPG utilizado
   * @param mestre nome do mestre
   * @param limiteJogadores limite de jogadores
   */
  public void cadastrarCampanha(
      String nome, String sistema, String mestre, int limiteJogadores) {
    if (nome == null || nome.isBlank()) {
      throw new IllegalArgumentException("Nome da campanha não pode ser vazio");
    }
    if (limiteJogadores < 1 || limiteJogadores > 8) {
      throw new IllegalArgumentException("Limite de jogadores deve estar entre 1 e 8");
    }

    campanhaRepositorio.salvar(new Campanha(nome, sistema, mestre, limiteJogadores));
  }

  /**
   * Lista campanhas em ordem alfabética pelo nome.
   *
   * @return campanhas ordenadas
   */
  public List<Campanha> listarCampanhas() {
    return campanhaRepositorio.listar().stream()
        .sorted(Comparator.comparing(Campanha::getNome, String.CASE_INSENSITIVE_ORDER))
        .toList();
  }

  /**
   * Adiciona um jogador à campanha após validar a entrada e o limite.
   *
   * @param idCampanha identificador da campanha
   * @param nome nome do jogador
   */
  public void adicionarJogador(UUID idCampanha, String nome) {
    Campanha campanha = campanhaRepositorio.buscarPorId(idCampanha)
        .orElseThrow(() -> new IllegalArgumentException("Campanha não encontrada"));

    if (nome == null || nome.isBlank()) {
      throw new IllegalArgumentException("Nome do jogador não pode ser vazio");
    }
    if (campanha.getJogadores().contains(nome)) {
      throw new IllegalArgumentException("Jogador já está na campanha");
    }
    if (campanha.getJogadores().size() >= campanha.getLimiteJogadores()) {
      throw new IllegalArgumentException("Campanha cheia");
    }

    campanha.adicionarJogador(nome);
  }
}
