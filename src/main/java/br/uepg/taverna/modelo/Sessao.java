package br.uepg.taverna.modelo;

import java.time.LocalDateTime;
import java.util.UUID;

/** Representa uma sessao agendada para uma campanha. */
public class Sessao {
  /** Status possiveis para uma sessao. */
  public enum Status {
    AGENDADA
  }

  private final UUID id;
  private final UUID idCampanha;
  private final LocalDateTime dataHora;
  private final Status status;

  /**
   * Cria uma sessao agendada.
   *
   * @param idCampanha identificador da campanha
   * @param dataHora data e hora da sessao
   */
  public Sessao(UUID idCampanha, LocalDateTime dataHora) {
    this.id = UUID.randomUUID();
    this.idCampanha = idCampanha;
    this.dataHora = dataHora;
    this.status = Status.AGENDADA;
  }

  /**
   * Retorna o identificador da sessao.
   *
   * @return identificador da sessao
   */
  public UUID getId() {
    return id;
  }

  /**
   * Retorna o identificador da campanha.
   *
   * @return identificador da campanha
   */
  public UUID getIdCampanha() {
    return idCampanha;
  }

  /**
   * Retorna a data e hora da sessao.
   *
   * @return data e hora da sessao
   */
  public LocalDateTime getDataHora() {
    return dataHora;
  }

  /**
   * Retorna o status da sessao.
   *
   * @return status da sessao
   */
  public Status getStatus() {
    return status;
  }
}
