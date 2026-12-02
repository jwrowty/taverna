# Registro de uso de IA

Uma linha por uso do agente. Consumo: olhar o painel de uso do Copilot antes e depois da sessão.

| Data | Item / tarefa | Agente | O que pedi | Resultado: aceito, rejeitado ou corrigido | Por quê | Consumo aprox. |
|---|---|---|---|---|---|---|
| 30/11/2026 | Planejamento (spec, ADR, plano, instruções) | nenhum (Copilot) | — | — | Escrito sem o agente, para não gastar créditos, como pede o roteiro | 0 créditos |
| 01/12/2026 | — | Copilot (automático) | Upgrade do Java iniciado sozinho pelo VS Code | Rejeitado e desfeito com git restore | Projeto usa Java 21 (README); não foi pedido | ~1 crédito |
| 01/12/2026 | Item 1 — estrutura | implementador | Teste do menu (TDD) e depois implementação mínima | Aceito | Teste falhou antes, depois passou; código segue o ADR-001 | ~1 créditos (total da tarefa) |
| 01/12/2026 | Item 1 — estrutura | implementador | (ajuste automático) renomear método de teste por causa do Checkstyle | Aceito | Só mudou o nome; as asserções ficaram iguais | incluído acima |
| 01/12/2026 | H1 — campanhas | implementador | Testes de RF-01/RF-02 (TDD) | Corrigido | Agente não testou os limites válidos 1 e 8; adicionei o teste de fronteira à mão | ~2 créditos |
| 01/12/2026 | H1 — campanhas | implementador | Implementação mínima + menu | Aceito, com ressalvas | Segue o ADR-001; construtor com null e switch no menu anotados como smells para o item 5 | incluído acima |
| 02/12/2026 | H2 — jogadores | implementador | Testes de RF-03 (TDD) e implementação mínima | Corrigido | Agente não implementou a opção 3 do menu (critério 7); pedi de novo e ele adicionou com testes | ~3 créditos |
| 02/12/2026 | H2 — jogadores | implementador | (Checkstyle) nome de teste com "OL" maiúsculo | Corrigido por mim | Agente respeitou a regra de não alterar testes; renomeei só o método, sem mudar as asserções | incluído acima |
| 02/12/2026 | H3 — sessão | implementador | Testes de RF-04/RF-05/RNF-01 (TDD) | Corrigido | O ouvinte só recebia a sessão; o teste não garantia um aviso por jogador. Mudei o teste para conferir a lista [Aragorn, Legolas] | ~5 créditos (total da H3) |
| 02/12/2026 | H3 — sessão | implementador | Implementação (Clock, Observer, menu) | Aceito, com ressalva | Segue o ADR-001 e a mini-spec; o agente renomeou um teste (proibido), mas só o nome, sem mudar as asserções | incluído acima |
| 02/12/2026 | H3 — sessão | revisor | Parecer do PR da H3 | 1 achado aceito; 1 observação rejeitada | Aceito: data 31/02 virava 28/02 (corrigido com ResolverStyle.STRICT e teste novo). Rejeitado: arquivos fora do commit, porque a revisão foi feita antes do commit de propósito | incluído acima |
| 02/12/2026 | H3 — sessão | implementador | Correção da data inválida apontada pelo revisor | Aceito | Teste novo com 31/02 falhou antes e passou depois | ~0,9 crédito (incluído acima) |
| 02/12/2026 | Item 5 — refatoração | implementador | Remover construtor com null e checagens de null no MenuConsole | Aceito | Smell de generalidade especulativa apontado na revisão da H1; 28 testes passaram depois, e nos testes só mudou a criação do menu, sem alterar asserções | ~1 crédito |
| 02/12/2026 | Item 5 — documentação | nenhum | README de execução e relatório de smells | — | Escritos por mim, sem o agente | 0 créditos |