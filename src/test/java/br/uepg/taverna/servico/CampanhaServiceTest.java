package br.uepg.taverna.servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.uepg.taverna.modelo.Campanha;
import br.uepg.taverna.repositorio.CampanhaRepositorioEmMemoria;
import java.util.List;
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
}
