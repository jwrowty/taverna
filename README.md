# Taverna — organizador de mesas de RPG

Sistema simples para mestres de RPG organizarem suas campanhas: cadastrar a campanha e os jogadores e marcar sessões, avisando o grupo.

- **Autor:** Jhony Wesley Francisco — GitHub [@jwrowty](https://github.com/jwrowty)
- **Disciplina:** Engenharia de Software (203680), UEPG, 2026 — projeto do 2º bimestre, **versão individual simplificada**
- **Regra do projeto:** o agente (GitHub Copilot) propõe; eu decido e respondo pelos requisitos, pela arquitetura, pelos critérios e pelo código integrado.

## Tema e escopo

- **Para quem:** mestres de RPG de mesa que organizam uma ou mais campanhas com um grupo fixo de jogadores.
- **Qual problema:** combinar sessões por mensagem é confuso; o mestre perde o controle de quem está na mesa e de quando é a próxima sessão.
- **O que não entra:** login e senha, interface gráfica ou web, regras de sistemas de RPG (fichas, dados, combate), envio de e-mail ou WhatsApp, gravação dos dados em arquivo ou banco.

## Linguagem e tecnologia

Java 21 · Maven · JUnit 5 · Checkstyle (estilo Google) · aplicação de console · dados em memória atrás de interfaces de repositório ([ADR-001](docs/adr/ADR-001-arquitetura-em-camadas.md)).

## Como executar e testar

Pré-requisitos: **Java 21** e **Maven** instalados.

```bash
mvn test       # roda os testes
mvn verify     # testes + lint (o mesmo que o CI roda)
```

Para abrir o sistema (menu de console):

```bash
mvn -q compile
java -cp target/classes br.uepg.taverna.Main
```

Opções do menu: `1` cadastrar campanha, `2` listar campanhas, `3` adicionar jogador, `4` agendar sessão (data no formato `dd/MM/aaaa HH:mm`), `0` sair.

**Fora desta entrega:** H4 (confirmar presença, RF-06), deixada no backlog por causa do prazo.

## Definição de pronto

Um item do backlog só está **pronto** quando:

1. Todos os critérios de aceitação da história (em [docs/plano-de-teste.md](docs/plano-de-teste.md)) têm teste automatizado ou roteiro manual, e passam.
2. Os testes foram enviados num commit **antes** do código e falharam nesse commit (TDD).
3. `mvn verify` passa no CI do PR (testes + Checkstyle sem violações).
4. O código entrou na `main` por pull request, com a descrição preenchida (RF ligado, como testei, checklist) e um **comentário meu de autorrevisão** antes do merge.
5. Nenhuma regra do ADR-001 foi violada (nenhum acesso aos dados fora de `repositorio`).
6. O uso de IA na tarefa foi registrado em [docs/registro-ia.md](docs/registro-ia.md).
7. O backlog foi atualizado com o status do item e o link do PR.

## Onde está cada entregável

| # | Entregável | Arquivo |
|---|---|---|
| I1 | README | este arquivo |
| I2 | Spec | [specs/requisitos.md](specs/requisitos.md) · [specs/mini-spec.md](specs/mini-spec.md) |
| I3 | Histórias e backlog | [specs/backlog.md](specs/backlog.md) |
| I4 | ADR e diagrama | [docs/adr/ADR-001-arquitetura-em-camadas.md](docs/adr/ADR-001-arquitetura-em-camadas.md) · [docs/arquitetura.md](docs/arquitetura.md) |
| I5 | Plano de teste, testes e CI | [docs/plano-de-teste.md](docs/plano-de-teste.md) · `src/test/` · [.github/workflows/ci.yml](.github/workflows/ci.yml) |
| I6 | Configuração dos agentes | [.github/copilot-instructions.md](.github/copilot-instructions.md) · [.github/agents/](.github/agents/) |
| I7 | Registro de IA | [docs/registro-ia.md](docs/registro-ia.md) |
| I8 | Relatório de smells | [docs/relatorio-smells.md](docs/relatorio-smells.md) |
| I9 | Histórico Git e PRs | aba *Pull requests* do GitHub · regras em [docs/convencao-versionamento.md](docs/convencao-versionamento.md) |

A entrega parcial (planejamento) está na branch `entrega-parcial-01`, com índice em [ENTREGAPARCIAL01.md](ENTREGAPARCIAL01.md).
