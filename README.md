# Taverna — organizador de mesas de RPG

Sistema simples para mestres de RPG organizarem suas campanhas: cadastrar a campanha e os jogadores, marcar sessões e registrar quem confirmou presença.

Projeto individual da disciplina de Engenharia de Software (UEPG, 2026), feito com apoio de agentes do GitHub Copilot. Regra do projeto: **o agente propõe; eu decido e respondo pelo código.**

## Equipe

Projeto individual, combinado com o professor. Todos os papéis ficam com o único integrante.

| Nome completo | GitHub | Papel | O que cobre bem |
|---|---|---|---|
| Jhony Wesley Francisco | @jwrowty | Product Owner, Scrum Master e arquiteto técnico | programar, documentar |

**Justificativa dos papéis**
- **Product Owner:** sou eu quem joga e mestra RPG, então conheço o problema do usuário e posso priorizar o backlog.
- **Scrum Master:** sem equipe, a função é garantir que eu siga o processo (branch por tarefa, PR, CI, definição de pronto) mesmo com pouco tempo.
- **Arquiteto técnico:** as decisões técnicas (camadas, padrão Observer, ferramentas) precisam de um responsável, e o projeto é individual.

**Lacunas de perfil e como cubro:** *negociar com o cliente* — valido as histórias com colegas da minha mesa de RPG; *testar* — testes escritos antes do código (TDD) e critérios de aceitação definidos por mim, nunca pelo agente.

## Tema e escopo

- **Para quem:** mestres de RPG de mesa que organizam uma ou mais campanhas com um grupo fixo de jogadores.
- **Qual problema:** combinar sessões por mensagem é confuso; o mestre perde o controle de quando é a próxima sessão e de quem vai.
- **O que não entra:** login e senha, interface gráfica ou web, regras de sistemas de RPG (fichas, dados, combate), notificações por e-mail ou WhatsApp.

## Linguagem e tecnologia

- **Linguagem:** Java 21
- **Build e testes:** Maven, JUnit 5
- **Lint:** Checkstyle (estilo Google)
- **Interface:** aplicação de console
- **Dados:** em memória, atrás de interfaces de repositório (ver [ADR-001](docs/adr/ADR-001-arquitetura-em-camadas.md))

## Como executar

> Seção completada na entrega final, quando houver código.

```bash
mvn test       # roda os testes
mvn verify     # testes + lint (o mesmo que o CI roda)
```

## Definição de pronto

Um item do backlog só está **pronto** quando:

1. Todos os critérios de aceitação da história (em [docs/plano-de-teste.md](docs/plano-de-teste.md)) foram cumpridos.
2. Existe pelo menos um teste automatizado novo que **falhou antes** da implementação e passa depois (TDD).
3. `mvn verify` passa no CI (testes + Checkstyle sem violações).
4. O código entrou na `main` por pull request, com parecer do agente revisor e **aprovação humana minha** registrada no PR.
5. Nenhuma regra do ADR-001 foi violada (nenhum acesso aos dados fora da camada de repositório).
6. O uso de IA na tarefa foi registrado em `docs/registro-ia.md` (pedido, resultado, aceito/rejeitado/corrigido, consumo).
7. A documentação afetada (README, spec ou backlog) foi atualizada no mesmo PR.

## Documentos

Índice completo dos entregáveis: [ENTREGAPARCIAL01.md](ENTREGAPARCIAL01.md).
