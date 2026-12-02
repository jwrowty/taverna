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
| 02/12/2026 | H2 — jogadores | implementador | Testes de RF-03 (TDD) e implementação mínima | Corrigido | Agente não implementou a opção 3 do menu (critério 7); pedi de novo e ele adicionou com testes | ~X créditos |
| 02/12/2026 | H2 — jogadores | implementador | (Checkstyle) nome de teste com "OL" maiúsculo | Corrigido por mim | Agente respeitou a regra de não alterar testes; renomeei só o método, sem mudar as asserções | incluído acima |