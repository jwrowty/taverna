package br.uepg.taverna.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/** Representa uma campanha de RPG. */
public class Campanha {
  private final UUID id;
  private final String nome;
  private final String sistema;
  private final String mestre;
  private final int limiteJogadores;
  private final List<String> jogadores;

  /**
   * Cria uma campanha com os dados informados.
   *
   * @param nome nome da campanha
   * @param sistema sistema de RPG utilizado
   * @param mestre nome do mestre
   * @param limiteJogadores limite de jogadores
   */
  public Campanha(String nome, String sistema, String mestre, int limiteJogadores) {
    this.id = UUID.randomUUID();
    this.nome = nome;
    this.sistema = sistema;
    this.mestre = mestre;
    this.limiteJogadores = limiteJogadores;
    this.jogadores = new ArrayList<>();
  }

  /**
   * Retorna o identificador da campanha.
   *
   * @return identificador da campanha
   */
  public UUID getId() {
    return id;
  }

  /**
   * Retorna o nome da campanha.
   *
   * @return nome da campanha
   */
  public String getNome() {
    return nome;
  }

  /**
   * Retorna o sistema de RPG.
   *
   * @return sistema de RPG
   */
  public String getSistema() {
    return sistema;
  }

  /**
   * Retorna o nome do mestre.
   *
   * @return nome do mestre
   */
  public String getMestre() {
    return mestre;
  }

  /**
   * Retorna o limite de jogadores.
   *
   * @return limite de jogadores
   */
  public int getLimiteJogadores() {
    return limiteJogadores;
  }

  /**
   * Retorna a lista somente para leitura dos jogadores.
   *
   * @return lista de jogadores
   */
  public List<String> getJogadores() {
    return Collections.unmodifiableList(jogadores);
  }

  /**
   * Adiciona o nome de um jogador à campanha.
   *
   * @param nome nome do jogador
   */
  public void adicionarJogador(String nome) {
    jogadores.add(nome);
  }
}
