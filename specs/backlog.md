# Histórias e backlog — Taverna

## Histórias de usuário

Formato: "Como …, quero …, para …", com fluxo principal, fluxo alternativo e requisitos ligados. Cada história inclui a sua opção no menu de console, para poder ser usada seguindo o README.

### H1 — Cadastrar campanha
**Como** mestre, **quero** cadastrar uma campanha com nome, sistema e limite de jogadores, **para** organizar cada mesa separadamente.
- **Fluxo principal:** o mestre informa os dados → o sistema valida → a campanha aparece na lista.
- **Fluxo alternativo:** nome vazio ou limite fora de 1 a 8 → o sistema mostra o erro e não salva.
- **Requisitos:** RF-01, RF-02.

### H2 — Montar o grupo
**Como** mestre, **quero** adicionar jogadores à campanha, **para** saber quem faz parte da mesa.
- **Fluxo principal:** o mestre escolhe a campanha e digita o nome do jogador → o jogador entra na campanha.
- **Fluxo alternativo:** campanha cheia, inexistente ou nome repetido → erro e nada muda.
- **Requisitos:** RF-03, RNF-05.

### H3 — Marcar sessão
**Como** mestre, **quero** agendar a data e a hora da próxima sessão, **para** que todo o grupo saiba quando vamos jogar.
- **Fluxo principal:** o mestre informa campanha, data e hora → a sessão é criada → cada jogador recebe um aviso.
- **Fluxo alternativo:** data no passado ou já existe sessão no dia → erro.
- **Requisitos:** RF-04, RF-05, RNF-01. Detalhada em [mini-spec.md](mini-spec.md).

### H4 — Confirmar presença
**Como** jogador, **quero** dizer se vou ou não à sessão, **para** que o mestre saiba se dá para jogar.
- **Fluxo principal:** o jogador escolhe a sessão e responde "vou" ou "não vou" → a resposta fica registrada.
- **Fluxo alternativo:** o jogador muda de ideia → a resposta é atualizada. Jogador de fora da campanha → erro.
- **Requisitos:** RF-06.

## Backlog priorizado

Ordem definida por mim (Product Owner). Primeiro o que destrava o resto (estrutura e CI), depois o fluxo principal de uso: campanha → jogadores → sessão.

| # | Descrição | Tipo | Requisitos | Status |
|---|---|---|---|---|
| 1 | Estrutura em camadas (`apresentacao`, `servico`, `repositorio`, `modelo`), menu de console vazio, Maven, JUnit, Checkstyle e CI | Arquitetura | RNF-02, RNF-03, RNF-04 | ✅ Feito ([PR #2](https://github.com/jwrowty/taverna/pull/2)) |
| 2 | H1 — Cadastrar e listar campanhas | História | RF-01, RF-02 | ✅ Feito ([PR #3](https://github.com/jwrowty/taverna/pull/3)) |
| 3 | H2 — Adicionar jogadores à campanha | História | RF-03, RNF-05 | ✅ Feito ([PR #4](https://github.com/jwrowty/taverna/pull/4)) |
| 4 | H3 — Agendar sessão com aviso aos jogadores (Observer) | História | RF-04, RF-05, RNF-01 | ✅ Feito ([PR #5](https://github.com/jwrowty/taverna/pull/5)) |
| 5 | README de execução, registro de IA e relatório de smells com refatoração | Documentação | — | ⬜ A fazer |
| 6 | H4 — Confirmar ou recusar presença | História | RF-06 | ⬜ Fora do prazo, se não der tempo |

Legenda: ⬜ a fazer · 🟨 em andamento · ✅ feito (com link do PR).

> O prazo é curto (entrega em 03/12/2026), por isso o item 6 fica por último: o sistema já é útil sem ele.

## As histórias cobrem os requisitos?

| Requisito | História / item |
|---|---|
| RF-01, RF-02 | H1 (item 2) |
| RF-03 | H2 (item 3) |
| RF-04, RF-05 | H3 (item 4) |
| RF-06 | H4 (item 6) |
| RNF-01 | H3 (item 4) |
| RNF-02, RNF-03, RNF-04 | Item 1 e definição de pronto |
| RNF-05 | H2 (item 3) |
