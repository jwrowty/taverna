# Plano de teste — Taverna

## 1. O que será testado

As regras de negócio da camada `servico` (campanhas, jogadores, sessões, presença e avisos), o repositório em memória e o desempenho do RNF-01. O menu de console é testado só manualmente.

## 2. Níveis de teste

| Nível | O que cobre | Como |
|---|---|---|
| Unidade | Cada método de `CampanhaService` e `SessaoService`; validações do modelo | JUnit 5, com repositórios em memória e `Clock` fixo |
| Componentes | Serviço + repositório em memória + Observer funcionando juntos | JUnit 5 |
| Sistema | Fluxo completo no console: criar campanha → adicionar jogadores → agendar → confirmar → listar | Roteiro manual, executado antes da entrega |
| Aceitação | Critérios da tabela da seção 6 | Testes automatizados quando possível; os demais por roteiro manual |

## 3. Item do backlog com teste escrito antes do código (TDD)

**Item 4 — H3, agendar sessão.** Os testes dos critérios da [mini-spec](../specs/mini-spec.md) (data no passado, conflito no mesmo dia, aviso a cada jogador) serão escritos primeiro, executados para **falhar de propósito**, e só depois o `SessaoService.agendar` será implementado.

**Pior candidato a TDD:** o item 8 (menu de console). Ele depende de entrada e saída do terminal e muda muito de forma; testar antes travaria o design sem ganho real. Fica com teste manual.

## 4. Registro dos resultados

- **Automáticos:** relatório do Maven Surefire gerado no CI a cada PR (`target/surefire-reports`), com o link do run do GitHub Actions no PR.
- **Manuais:** tabela abaixo, preenchida neste arquivo.

| Data | Requisito testado | Resultado esperado | Aprovado/reprovado | Observação |
|---|---|---|---|---|
| — | — | — | — | Preenchida durante a Sprint 1 |

## 5. Cronograma previsto

| Data | Atividade |
|---|---|
| 30/11 | Estrutura, CI e primeiro teste rodando no GitHub Actions |
| 01/12 | Testes e código de H1 e H2 |
| 02/12 | Testes (TDD) e código de H3, incluindo o teste de desempenho do RNF-01 |
| 03/12 | Testes e código de H4; teste de sistema manual |
| 04/12 | Revisão final, registro dos resultados e entrega |

## 6. Critérios de aceitação das 3 histórias mais prioritárias

Critérios escritos por mim, não pelo agente. **A** = automatizável, **M** = manual.

| História | Critério | Tipo | A/M |
|---|---|---|---|
| H1 — Cadastrar campanha | Campanha com dados válidos aparece na listagem com 0 jogadores. | Funcional | A |
| H1 — Cadastrar campanha | Nome vazio ou limite fora de 1 a 8 gera erro e nada é salvo. | Funcional | A |
| H1 — Cadastrar campanha | Nenhuma classe de `apresentacao` acessa `repositorio` (RNF-02). | **Não funcional** | M (revisão do PR) |
| H2 — Montar o grupo | Adicionar jogador além do limite gera "Campanha cheia". | Funcional | A |
| H2 — Montar o grupo | Nome repetido na mesma campanha é recusado. | Funcional | A |
| H2 — Montar o grupo | O modelo `Jogador` não tem campos além do nome (RNF-05). | **Não funcional** | A |
| H3 — Marcar sessão | Data no passado ou conflito no mesmo dia geram erro e nada é salvo. | Funcional | A |
| H3 — Marcar sessão | Cada jogador da campanha recebe exatamente um aviso. | Funcional | A |
| H3 — Marcar sessão | Com 1.000 sessões, agendar e listar levam menos de 200 ms (RNF-01). | **Não funcional** | A |

> Atenção: testes fracos aprovam soluções erradas. Por isso os critérios vêm antes do código e o agente não pode alterar um teste para fazê-lo passar.
