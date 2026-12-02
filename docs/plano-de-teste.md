# Plano de teste — Taverna

## 1. O que será testado

As regras de negócio da camada `servico` (campanhas, jogadores, sessões e avisos), o repositório em memória e o desempenho do RNF-01. O menu de console é testado manualmente.

## 2. Níveis de teste

| Nível | O que cobre | Como |
|---|---|---|
| Unidade | Cada método de `CampanhaService` e `SessaoService`; validações do modelo | JUnit 5, com repositórios em memória e `Clock` fixo |
| Componentes | Serviço + repositório em memória + Observer funcionando juntos | JUnit 5 |
| Sistema | Fluxo completo no console: criar campanha → adicionar jogadores → agendar sessão | Roteiro manual, antes da entrega |
| Aceitação | Critérios da tabela da seção 6 | Automatizados quando possível; os demais pelo roteiro manual |

## 3. Teste escrito antes do código (TDD)

Em **todas as histórias**, os testes dos critérios de aceitação são escritos e enviados num commit **antes** da implementação (`test(#n): ...`), rodando e **falhando de propósito**. Só depois vem o commit com o código (`feat(#n): ...`). O histórico do PR serve de evidência.

Exemplo principal: **item 4 — H3, agendar sessão**, seguindo os critérios da [mini-spec](../specs/mini-spec.md).

**Pior candidato a TDD:** o menu de console. Ele depende de entrada e saída do terminal e muda muito de forma; testar antes travaria o design sem ganho. Fica com teste manual.

## 4. Registro dos resultados

- **Automáticos:** execução do GitHub Actions em cada PR (link no próprio PR) e relatórios do Surefire em `target/surefire-reports`.
- **Manuais:** tabela abaixo.

| Data | Requisito testado | Resultado esperado | Aprovado/reprovado | Observação |
|---|---|---|---|---|
| 01/12/2026 | RF-01, RF-02 (H1) | Cadastrar "Teste/Daggerheart/Jhony/5" e listar: aparece com 0 jogadores | Aprovado | Teste manual no console |
| 01/12/2026 | RF-02 (H1) | Listar sem campanhas: "Nenhuma campanha cadastrada" | Aprovado | Teste manual no console |
| 01/12/2026 | RF-01 (H1) | Cadastrar com limite 9: recusado com mensagem de erro | Aprovado | Teste manual no console |
| 02/12/2026 | RF-03 (H2) | Limite 2: Ana e Bia entram; Caio recusado com "Campanha cheia" | Aprovado | Teste manual no console |
| 02/12/2026 | RF-03 (H2) | Nome repetido na mesma campanha recusado | Aprovado | Teste manual no console |
| 02/12/2026 | RF-04, RF-05 (H3) | Sessão futura criada e 2 avisos (Ana e Bia) | Aprovado | Teste manual no console |
| 02/12/2026 | RF-04 (H3) | Segunda sessão no mesmo dia recusada; data no passado recusada | Aprovado | Teste manual no console |
| 02/12/2026 | RF-04 (H3) | Data inexistente 31/02/2027 recusada com "Data inválida" | Aprovado | Achado do agente revisor, corrigido |

## 5. Cronograma previsto

| Quando | Atividade |
|---|---|
| 01/12 (noite) | Item 1: estrutura, menu vazio e CI verde |
| 02/12 | Itens 2 e 3: testes e código de H1 e H2 |
| 03/12 (manhã, até 12h) | Item 4 (H3) e item 5 (README, registro de IA, smells); teste de sistema manual |

## 6. Critérios de aceitação das 3 histórias mais prioritárias

Critérios escritos por mim, não pelo agente. **A** = automatizado, **M** = manual. Inclui casos que a regra **recusa**.

| História | Critério | Tipo | A/M |
|---|---|---|---|
| H1 — Cadastrar campanha | Campanha válida aparece na listagem com 0 jogadores; listagem em ordem alfabética. | Funcional | A |
| H1 — Cadastrar campanha | **Recusa:** nome vazio ou limite 0 ou 9 gera erro e nada é salvo. | Funcional | A |
| H1 — Cadastrar campanha | Nenhuma classe de `apresentacao` acessa `repositorio` (RNF-02). | **Não funcional** | M (autorrevisão do PR) |
| H2 — Montar o grupo | Jogador adicionado aparece na campanha. | Funcional | A |
| H2 — Montar o grupo | **Recusa:** campanha cheia, campanha inexistente e nome repetido geram erro. | Funcional | A |
| H2 — Montar o grupo | O modelo `Jogador` só tem o nome (RNF-05). | **Não funcional** | M (autorrevisão do PR) |
| H3 — Marcar sessão | Sessão futura é criada e cada jogador recebe exatamente um aviso; sem jogadores, nenhum aviso. | Funcional | A |
| H3 — Marcar sessão | **Recusa:** data no passado, conflito no mesmo dia e campanha inexistente geram erro e nada é salvo. | Funcional | A |
| H3 — Marcar sessão | Com 1.000 sessões, agendar leva menos de 200 ms (RNF-01). | **Não funcional** | A |

> Testes fracos aprovam soluções erradas. Por isso os critérios vêm antes do código, e o agente não pode alterar um teste para fazê-lo passar.
