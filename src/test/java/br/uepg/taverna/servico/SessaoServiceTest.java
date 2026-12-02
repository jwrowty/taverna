package br.uepg.taverna.servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.uepg.taverna.modelo.Sessao;
import br.uepg.taverna.repositorio.CampanhaRepositorioEmMemoria;
import br.uepg.taverna.repositorio.SessaoRepositorioEmMemoria;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SessaoServiceTest {
  private static final Clock RELOGIO_FIXO =
      Clock.fixed(Instant.parse("2026-12-02T12:00:00Z"), ZoneOffset.UTC);

  private CampanhaRepositorioEmMemoria campanhaRepositorio;
  private CampanhaService campanhaService;
  private SessaoRepositorioEmMemoria sessaoRepositorio;
  private SessaoService sessaoService;

  @BeforeEach
  void configurar() {
    campanhaRepositorio = new CampanhaRepositorioEmMemoria();
    campanhaService = new CampanhaService(campanhaRepositorio);
    sessaoRepositorio = new SessaoRepositorioEmMemoria();
    sessaoService = new SessaoService(
        campanhaRepositorio, sessaoRepositorio, RELOGIO_FIXO);
  }

  @Test
  void rf04_deveAgendarSessaoFuturaComStatusEIdentificadorUnico() {
    UUID idCampanha = criarCampanha("Astravia");

    sessaoService.agendar(idCampanha, LocalDateTime.of(2026, 12, 3, 19, 0));
    sessaoService.agendar(idCampanha, LocalDateTime.of(2026, 12, 4, 19, 0));

    List<Sessao> sessoes = sessaoRepositorio.listar();
    assertEquals(2, sessoes.size());
    assertEquals("AGENDADA", sessoes.get(0).getStatus().toString());
    assertNotNull(sessoes.get(0).getId());
    assertNotEquals(sessoes.get(0).getId(), sessoes.get(1).getId());
  }

  @Test
  void rf04_deveRecusarSessaoNoPassadoSemSalvar() {
    UUID idCampanha = criarCampanha("Astravia");

    IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
        () -> sessaoService.agendar(idCampanha, LocalDateTime.of(2026, 12, 2, 11, 59)));

    assertEquals("A sessão precisa ser no futuro", erro.getMessage());
    assertTrue(sessaoRepositorio.listar().isEmpty());
  }

  @Test
  void rf04_deveRecusarSegundaSessaoNoMesmoDiaSemSalvar() {
    UUID idCampanha = criarCampanha("Astravia");
    sessaoService.agendar(idCampanha, LocalDateTime.of(2026, 12, 3, 19, 0));

    IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
        () -> sessaoService.agendar(idCampanha, LocalDateTime.of(2026, 12, 3, 20, 0)));

    assertEquals("Já existe sessão neste dia", erro.getMessage());
    assertEquals(1, sessaoRepositorio.listar().size());
  }

  @Test
  void rf04_deveRecusarCampanhaInexistente() {
    IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
        () -> sessaoService.agendar(UUID.randomUUID(), LocalDateTime.of(2026, 12, 3, 19, 0)));

    assertEquals("Campanha não encontrada", erro.getMessage());
    assertTrue(sessaoRepositorio.listar().isEmpty());
  }

  @Test
  void rf05_deveAvisarCadaJogadorUmaVezAoAgendar() {
    UUID idCampanha = criarCampanha("Astravia", "Aragorn", "Legolas");
    OuvinteFalso ouvinte = new OuvinteFalso();
    sessaoService.adicionarOuvinte(ouvinte);

    sessaoService.agendar(idCampanha, LocalDateTime.of(2026, 12, 3, 19, 0));

    assertEquals(List.of("Aragorn", "Legolas"), ouvinte.jogadoresAvisados);
  }

  @Test
  void rf05_deveAgendarSemAvisosQuandoCampanhaNaoTemJogadores() {
    UUID idCampanha = criarCampanha("Astravia");
    OuvinteFalso ouvinte = new OuvinteFalso();
    sessaoService.adicionarOuvinte(ouvinte);

    sessaoService.agendar(idCampanha, LocalDateTime.of(2026, 12, 3, 19, 0));

    assertTrue(ouvinte.jogadoresAvisados.isEmpty());
    assertEquals(1, sessaoRepositorio.listar().size());
  }

  @Test
  void rnf01_deveAgendarEmMenosDeDuzentosMilissegundosComMilSessoes() {
    UUID idCampanha = criarCampanha("Astravia");
    LocalDateTime primeiraData = LocalDateTime.of(2027, 1, 1, 19, 0);
    for (int indice = 0; indice < 1000; indice++) {
      sessaoService.agendar(idCampanha, primeiraData.plusDays(indice));
    }

    LocalDateTime novaData = primeiraData.plusDays(1000);
    long inicio = System.nanoTime();
    sessaoService.agendar(idCampanha, novaData);
    long duracaoNanos = System.nanoTime() - inicio;

    assertTrue(duracaoNanos < 200_000_000L,
        "Agendamento levou " + duracaoNanos / 1_000_000 + " ms");
  }

  private UUID criarCampanha(String nome, String... jogadores) {
    campanhaService.cadastrarCampanha(nome, "Daggerheart", "Mestre", 8);
    UUID idCampanha = campanhaService.listarCampanhas().get(0).getId();
    for (String jogador : jogadores) {
      campanhaService.adicionarJogador(idCampanha, jogador);
    }
    return idCampanha;
  }

  private static class OuvinteFalso implements OuvinteDeSessao {
    private final List<String> jogadoresAvisados = new ArrayList<>();

    @Override
    public void sessaoAgendada(Sessao sessao, String jogador) {
      jogadoresAvisados.add(jogador);
    }
  }
}