# Instruções para o Copilot — projeto Taverna

## Objetivo
Taverna é um organizador de mesas de RPG em Java, de console: campanhas, jogadores, sessões e confirmação de presença. A especificação está em `specs/requisitos.md`, as histórias em `specs/backlog.md`.

## Arquitetura (regra do ADR-001)
**Arquitetura em camadas: `apresentacao` → `servico` → `repositorio`, com `modelo` compartilhado. Nenhum acesso aos dados fora da camada `repositorio`; cada camada só chama a de baixo.**
- O serviço depende das **interfaces** de repositório, nunca da implementação em memória diretamente.
- Avisos de sessão usam o padrão **Observer** (`OuvinteDeSessao`); o serviço não escreve no console.
- Datas: use o `java.time.Clock` injetado. Nunca chame `LocalDateTime.now()` sem o `Clock`.

## Comandos
- Testes: `mvn test`
- Testes + lint (o que o CI roda): `mvn verify`
- Pacote base: `br.uepg.taverna`

## Convenções
- Java 21, estilo Google (indentação de 2 espaços), validado pelo Checkstyle.
- Nomes de classes, métodos e variáveis em **português**, sem acentos (`agendarSessao`, `CampanhaService`).
- Erros de regra de negócio: `IllegalArgumentException` com mensagem em português, igual à da spec.
- Um teste JUnit 5 por critério de aceitação, com nome descritivo (`deveRecusarSessaoNoPassado`).

## Proibições
- Não colocar segredos, tokens ou senhas no repositório.
- Não alterar código sem teste correspondente; não apagar nem enfraquecer um teste para fazê-lo passar.
- Não adicionar dependências ao `pom.xml` sem pedir.
- Não implementar nada fora da história pedida.
- Não fazer merge nem push na `main`.

## Responsabilidade
Quem aprova e faz o merge do PR (o humano) responde pelo código integrado. O agente propõe; o humano decide.
