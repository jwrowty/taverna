package br.uepg.taverna.apresentacao;

import br.uepg.taverna.modelo.Campanha;
import br.uepg.taverna.servico.CampanhaService;
import br.uepg.taverna.servico.SessaoService;
import java.io.PrintStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

/** Menu interativo da aplicacao. */
public class MenuConsole {
  private static final DateTimeFormatter FORMATO_DATA =
      DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
          .withResolverStyle(ResolverStyle.STRICT);

  private final Scanner entrada;
  private final PrintStream saida;
  private final CampanhaService campanhaService;
  private final SessaoService sessaoService;

  /**
   * Cria o menu com os fluxos de entrada e saida informados.
   *
   * @param entrada fluxo de entrada do menu
   * @param saida fluxo de saida do menu
   */
  public MenuConsole(Scanner entrada, PrintStream saida) {
    this(entrada, saida, null, null);
  }

  /**
   * Cria o menu com os fluxos e o serviço de campanhas informados.
   *
   * @param entrada fluxo de entrada do menu
   * @param saida fluxo de saida do menu
   * @param campanhaService serviço de campanhas
   */
  public MenuConsole(Scanner entrada, PrintStream saida, CampanhaService campanhaService) {
    this(entrada, saida, campanhaService, null);
  }

  /**
   * Cria o menu com os fluxos e os servicos informados.
   *
   * @param entrada fluxo de entrada do menu
   * @param saida fluxo de saida do menu
   * @param campanhaService servico de campanhas
   * @param sessaoService servico de sessoes
   */
  public MenuConsole(
      Scanner entrada,
      PrintStream saida,
      CampanhaService campanhaService,
      SessaoService sessaoService) {
    this.entrada = entrada;
    this.saida = saida;
    this.campanhaService = campanhaService;
    this.sessaoService = sessaoService;
  }

  /** Exibe o menu ate que a opcao de sair seja selecionada. */
  public void executar() {
    while (true) {
      saida.println("1 - Cadastrar campanha");
      saida.println("2 - Listar campanhas");
      saida.println("3 - Adicionar jogador");
      saida.println("4 - Agendar sessão");
      saida.println("0 - Sair");
      if (!entrada.hasNextLine()) {
        return;
      }
      String opcao = entrada.nextLine();
      switch (opcao) {
        case "1" -> cadastrarCampanha();
        case "2" -> listarCampanhas();
        case "3" -> adicionarJogador();
        case "4" -> agendarSessao();
        case "0" -> {
          return;
        }
        default -> saida.println("Opcao invalida");
      }
    }
  }

  private void cadastrarCampanha() {
    if (campanhaService == null) {
      throw new IllegalStateException("Servico de campanhas nao configurado");
    }

    saida.println("Nome da campanha:");
    String nome = lerLinha();
    saida.println("Sistema de RPG:");
    String sistema = lerLinha();
    saida.println("Nome do mestre:");
    String mestre = lerLinha();
    saida.println("Limite de jogadores:");
    String limiteTexto = lerLinha();
    try {
      int limiteJogadores = Integer.parseInt(limiteTexto);
      campanhaService.cadastrarCampanha(nome, sistema, mestre, limiteJogadores);
      saida.println("Campanha cadastrada");
    } catch (IllegalArgumentException excecao) {
      saida.println(excecao.getMessage());
    }
  }

  private void listarCampanhas() {
    if (campanhaService == null) {
      throw new IllegalStateException("Servico de campanhas nao configurado");
    }
    var campanhas = campanhaService.listarCampanhas();
    if (campanhas.isEmpty()) {
      saida.println("Nenhuma campanha cadastrada");
      return;
    }
    for (Campanha campanha : campanhas) {
      saida.println(campanha.getNome() + " - " + campanha.getSistema()
          + " - " + campanha.getJogadores().size() + " jogadores");
    }
  }

  private void adicionarJogador() {
    if (campanhaService == null) {
      throw new IllegalStateException("Servico de campanhas nao configurado");
    }

    var campanhas = campanhaService.listarCampanhas();
    if (campanhas.isEmpty()) {
      saida.println("Nenhuma campanha cadastrada");
      return;
    }
    for (int indice = 0; indice < campanhas.size(); indice++) {
      Campanha campanha = campanhas.get(indice);
      saida.println((indice + 1) + " - " + campanha.getNome() + " - "
          + campanha.getSistema() + " - " + campanha.getJogadores().size() + " jogadores");
    }

    saida.println("Numero da campanha:");
    String numeroTexto = lerLinha();
    int numeroCampanha;
    try {
      numeroCampanha = Integer.parseInt(numeroTexto);
    } catch (NumberFormatException excecao) {
      saida.println("Numero de campanha invalido");
      return;
    }
    if (numeroCampanha < 1 || numeroCampanha > campanhas.size()) {
      saida.println("Numero de campanha invalido");
      return;
    }

    saida.println("Nome do jogador:");
    String nomeJogador = lerLinha();
    try {
      campanhaService.adicionarJogador(
          campanhas.get(numeroCampanha - 1).getId(), nomeJogador);
      saida.println("Jogador adicionado");
    } catch (IllegalArgumentException excecao) {
      saida.println(excecao.getMessage());
    }
  }

  private void agendarSessao() {
    if (campanhaService == null || sessaoService == null) {
      throw new IllegalStateException("Servico de sessoes nao configurado");
    }

    var campanhas = campanhaService.listarCampanhas();
    if (campanhas.isEmpty()) {
      saida.println("Nenhuma campanha cadastrada");
      return;
    }
    for (int indice = 0; indice < campanhas.size(); indice++) {
      Campanha campanha = campanhas.get(indice);
      saida.println((indice + 1) + " - " + campanha.getNome() + " - "
          + campanha.getSistema() + " - " + campanha.getJogadores().size() + " jogadores");
    }

    saida.println("Numero da campanha:");
    String numeroTexto = lerLinha();
    int numeroCampanha;
    try {
      numeroCampanha = Integer.parseInt(numeroTexto);
    } catch (NumberFormatException excecao) {
      saida.println("Numero de campanha invalido");
      return;
    }
    if (numeroCampanha < 1 || numeroCampanha > campanhas.size()) {
      saida.println("Numero de campanha invalido");
      return;
    }

    saida.println("Data e hora (dd/MM/yyyy HH:mm):");
    String dataHoraTexto = lerLinha();
    try {
      LocalDateTime dataHora = LocalDateTime.parse(dataHoraTexto, FORMATO_DATA);
      sessaoService.agendar(campanhas.get(numeroCampanha - 1).getId(), dataHora);
      saida.println("Sessao agendada");
    } catch (DateTimeParseException excecao) {
      saida.println("Data inválida");
    } catch (IllegalArgumentException excecao) {
      saida.println(excecao.getMessage());
    }
  }

  private String lerLinha() {
    if (!entrada.hasNextLine()) {
      throw new IllegalStateException("Entrada encerrada durante o cadastro");
    }
    return entrada.nextLine();
  }
}
