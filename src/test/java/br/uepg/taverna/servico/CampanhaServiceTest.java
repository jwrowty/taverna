package br.uepg.taverna.servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.uepg.taverna.modelo.Campanha;
import br.uepg.taverna.repositorio.CampanhaRepositorioEmMemoria;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CampanhaServiceTest {
  private CampanhaService campanhaService;

  @BeforeEach
  void configurar() {
    campanhaService = new CampanhaService(new CampanhaRepositorioEmMemoria());
  }

  @Test
  void rf01_deveCadastrarCampanhaComZeroJogadores() {
    campanhaService.cadastrarCampanha("Astravia", "Daggerheart", "Jhony", 5);

    List<Campanha> campanhas = campanhaService.listarCampanhas();

    assertEquals(1, campanhas.size());
    assertEquals("Astravia", campanhas.get(0).getNome());
    assertEquals("Daggerheart", campanhas.get(0).getSistema());
    assertEquals("Jhony", campanhas.get(0).getMestre());
    assertEquals(5, campanhas.get(0).getLimiteJogadores());
    assertTrue(campanhas.get(0).getJogadores().isEmpty());
  }

  @Test
  void rf02_deveListarCampanhasEmOrdemAlfabetica() {
    campanhaService.cadastrarCampanha("Zorya", "D&D", "Mestre 1", 3);
    campanhaService.cadastrarCampanha("Astravia", "Daggerheart", "Mestre 2", 5);

    List<Campanha> campanhas = campanhaService.listarCampanhas();

    assertEquals(List.of("Astravia", "Zorya"),
        campanhas.stream().map(Campanha::getNome).toList());
  }

  @Test
  void rf02_deveListarVazioQuandoNaoHaCampanhas() {
    assertTrue(campanhaService.listarCampanhas().isEmpty());
  }

  @Test
  void rf01_deveRecusarNomeVazioSemSalvar() {
    assertThrows(IllegalArgumentException.class,
        () -> campanhaService.cadastrarCampanha("", "Daggerheart", "Jhony", 5));

    assertTrue(campanhaService.listarCampanhas().isEmpty());
  }

  @Test
  void rf01_deveRecusarLimiteZeroSemSalvar() {
    assertThrows(IllegalArgumentException.class,
        () -> campanhaService.cadastrarCampanha("Astravia", "Daggerheart", "Jhony", 0));

    assertTrue(campanhaService.listarCampanhas().isEmpty());
  }

  @Test
  void rf01_deveRecusarLimiteNoveSemSalvar() {
    assertThrows(IllegalArgumentException.class,
        () -> campanhaService.cadastrarCampanha("Astravia", "Daggerheart", "Jhony", 9));

    assertTrue(campanhaService.listarCampanhas().isEmpty());
  }
  
  @Test
  void rf01_deveAceitarLimitesDeUmAteOito() {
    campanhaService.cadastrarCampanha("Astravia", "Daggerheart", "Jhony", 1);
    campanhaService.cadastrarCampanha("Zorya", "D&D", "Jhony", 8);

    assertEquals(2, campanhaService.listarCampanhas().size());
  }

  @Test
  void rf03_deveAdicionarJogadorPeloNomeNaCampanha() {
    UUID idCampanha = criarCampanha("Astravia", 2);

    campanhaService.adicionarJogador(idCampanha, "Aragorn");

    assertEquals(List.of("Aragorn"), buscarCampanha(idCampanha).getJogadores());
  }

  @Test
  void rf03_deveRecusarJogadorQuandoCampanhaEstaCheiaSemAlterarCampanha() {
    UUID idCampanha = criarCampanha("Astravia", 2);
    campanhaService.adicionarJogador(idCampanha, "Aragorn");
    campanhaService.adicionarJogador(idCampanha, "Legolas");

    IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
        () -> campanhaService.adicionarJogador(idCampanha, "Gimli"));

    assertEquals("Campanha cheia", erro.getMessage());
    assertEquals(List.of("Aragorn", "Legolas"), buscarCampanha(idCampanha).getJogadores());
  }

  @Test
  void rf03_deveRecusarNomeRepetidoNaCampanhaSemAlterarCampanha() {
    UUID idCampanha = criarCampanha("Astravia", 2);
    campanhaService.adicionarJogador(idCampanha, "Aragorn");

    IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
        () -> campanhaService.adicionarJogador(idCampanha, "Aragorn"));

    assertEquals("Jogador já está na campanha", erro.getMessage());
    assertEquals(List.of("Aragorn"), buscarCampanha(idCampanha).getJogadores());
  }

  @Test
  void rf03_deveRecusarCampanhaInexistente() {
    IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
        () -> campanhaService.adicionarJogador(UUID.randomUUID(), "Aragorn"));

    assertEquals("Campanha não encontrada", erro.getMessage());
    assertTrue(campanhaService.listarCampanhas().isEmpty());
  }

  @Test
  void rf03_deveRecusarNomeVazioSemAlterarCampanha() {
    UUID idCampanha = criarCampanha("Astravia", 2);

    assertThrows(IllegalArgumentException.class,
        () -> campanhaService.adicionarJogador(idCampanha, ""));

    assertTrue(buscarCampanha(idCampanha).getJogadores().isEmpty());
  }

  @Test
  void rf03_deveAceitarJogadoresAteOLimiteDaCampanha() {
    UUID idCampanha = criarCampanha("Astravia", 2);

    campanhaService.adicionarJogador(idCampanha, "Aragorn");
    campanhaService.adicionarJogador(idCampanha, "Legolas");

    assertEquals(List.of("Aragorn", "Legolas"), buscarCampanha(idCampanha).getJogadores());
  }

  private UUID criarCampanha(String nome, int limiteJogadores) {
    campanhaService.cadastrarCampanha(nome, "Daggerheart", "Jhony", limiteJogadores);
    return campanhaService.listarCampanhas().get(0).getId();
  }

  private Campanha buscarCampanha(UUID idCampanha) {
    return campanhaService.listarCampanhas().stream()
        .filter(campanha -> campanha.getId().equals(idCampanha))
        .findFirst()
        .orElseThrow();
  }
}
