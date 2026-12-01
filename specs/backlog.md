# Histórias e backlog — Taverna

## Histórias de usuário

Formato: "Como …, quero …, para …", com fluxo principal, fluxo alternativo e requisitos ligados.

### H1 — Cadastrar campanha
**Como** mestre, **quero** cadastrar uma campanha com nome, sistema e limite de jogadores, **para** organizar cada mesa separadamente.
- **Fluxo principal:** o mestre informa os dados → o sistema valida → a campanha aparece na lista.
- **Fluxo alternativo:** nome vazio ou limite fora de 1 a 8 → o sistema mostra o erro e não salva.
- **Requisitos:** RF-01, RF-02.

### H2 — Montar o grupo
**Como** mestre, **quero** adicionar jogadores à campanha, **para** saber quem faz parte da mesa.
- **Fluxo principal:** o mestre escolhe a campanha e digita o nome do jogador → o jogador entra na campanha.
- **Fluxo alternativo:** campanha cheia ou nome repetido → erro e nada muda.
- **Requisitos:** RF-03, RNF-05.

### H3 — Marcar sessão
**Como** mestre, **quero** agendar a data e a hora da próxima sessão, **para** que todo o grupo saiba quando vamos jogar.
- **Fluxo principal:** o mestre informa campanha, data e hora → a sessão é criada → cada jogador recebe um aviso.
- **Fluxo alternativo:** data no passado ou já existe sessão no dia → erro.
- **Requisitos:** RF-04, RF-07, RNF-01. Detalhada em [mini-spec.md](mini-spec.md).

### H4 — Confirmar presença
**Como** jogador, **quero** dizer se vou ou não à sessão, **para** que o mestre saiba se dá para jogar.
- **Fluxo principal:** o jogador escolhe a sessão e responde "vou" ou "não vou" → a resposta fica registrada.
- **Fluxo alternativo:** o jogador muda de ideia antes da sessão → a resposta é atualizada. Jogador de fora da campanha → erro.
- **Requisitos:** RF-05.

### H5 — Ver a agenda
**Como** mestre, **quero** ver as próximas sessões com quem confirmou, **para** decidir se mantenho ou remarco.
- **Fluxo principal:** o mestre escolhe a campanha → vê as sessões futuras em ordem, com confirmados, recusas e sem resposta.
- **Fluxo alternativo:** nenhuma sessão futura → mensagem "Nenhuma sessão marcada".
- **Requisitos:** RF-06, RNF-01.

## Backlog priorizado

Ordem definida pelo Product Owner. Prioridade: primeiro o que destrava o resto (estrutura e CI), depois o fluxo principal de uso (campanha → jogadores → sessão → presença).

| # | Descrição | Tipo | Sprint 1? |
|---|---|---|---|
| 1 | Criar estrutura do projeto em camadas (pacotes `apresentacao`, `servico`, `repositorio`, `modelo`), Maven, JUnit, Checkstyle e CI no GitHub Actions | Arquitetura | ✅ Sim |
| 2 | H1 — Cadastrar e listar campanhas | História | ✅ Sim |
| 3 | H2 — Adicionar jogadores à campanha | História | ✅ Sim |
| 4 | H3 — Agendar sessão, com aviso aos jogadores (Observer) | História | ✅ Sim |
| 5 | H4 — Confirmar ou recusar presença | História | ✅ Sim |
| 6 | Escrever a seção "Como executar" do README e o registro de uso de IA | Documentação | ✅ Sim |
| 7 | H5 — Ver próximas sessões com confirmados | História | ❌ Não (Sprint 2) |
| 8 | Menu de console ligando todas as funções | História | ❌ Não (Sprint 2) |

**Sprint 1:** itens 1 a 6 (30/11 a 04/12/2026). O que não terminar volta ao backlog.

> As horas não foram estimadas nesta etapa (estimativas são tema da aula B02A02).

## As histórias cobrem os requisitos essenciais?

Conferência feita cruzando histórias e requisitos:

| Requisito | História |
|---|---|
| RF-01, RF-02 | H1 |
| RF-03 | H2 |
| RF-04, RF-07 | H3 |
| RF-05 | H4 |
| RF-06 | H5 |

Todos os RF têm pelo menos uma história. Os RNF-02, RNF-03 e RNF-04 não viram história: são cobertos pelo item 1 do backlog (arquitetura e CI) e pela definição de pronto.
