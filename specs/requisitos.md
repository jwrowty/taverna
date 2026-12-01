# Requisitos — Taverna

Cada requisito tem um identificador e um critério de aceitação verificável.

## Requisitos funcionais (RF)

| ID | Descrição | Entradas | Saída / exceções | Critério de aceitação |
|---|---|---|---|---|
| RF-01 | Cadastrar campanha | nome, sistema de RPG, nome do mestre, número máximo de jogadores (1 a 8) | campanha criada com ID; erro se nome vazio ou limite fora de 1 a 8 | Ao cadastrar "Astravia / Daggerheart / Jhony / 5", a campanha aparece na listagem com 0 jogadores. Nome vazio ou limite 0 gera erro e nada é salvo. |
| RF-02 | Listar campanhas | — | lista com nome, sistema e quantidade de jogadores | Com 2 campanhas cadastradas, a listagem mostra as 2, em ordem alfabética. Sem campanhas, mostra "Nenhuma campanha cadastrada". |
| RF-03 | Adicionar jogador a uma campanha | ID da campanha, nome do jogador | jogador vinculado; erro se campanha cheia, inexistente ou jogador repetido | Numa campanha com limite 2 e 2 jogadores, adicionar um terceiro gera erro "Campanha cheia". Nome repetido na mesma campanha gera erro. |
| RF-04 | Agendar sessão | ID da campanha, data e hora | sessão criada com status "agendada"; erro se data no passado ou já houver sessão da mesma campanha no mesmo dia | Agendar para amanhã às 19h cria a sessão. Agendar para ontem gera erro. Segunda sessão no mesmo dia gera erro. |
| RF-05 | Confirmar ou recusar presença | ID da sessão, nome do jogador, resposta (vai / não vai) | presença registrada; pode ser alterada até o início da sessão; erro se o jogador não é da campanha | Jogador da campanha confirma e aparece em "confirmados". Ao mudar para "não vai", sai de "confirmados". Jogador de fora gera erro. |
| RF-06 | Ver próximas sessões de uma campanha | ID da campanha | sessões futuras em ordem de data, com confirmados, recusas e sem resposta | Com sessões em 05/12 e 12/12, a listagem mostra 05/12 primeiro, com a contagem de cada grupo. Sessões passadas não aparecem. |
| RF-07 | Avisar jogadores quando uma sessão é agendada | (disparado por RF-04) | mensagem no console para cada jogador da campanha | Ao agendar sessão numa campanha com 3 jogadores, aparecem 3 avisos, um por jogador. |

## Requisitos não funcionais (RNF)

| ID | Tipo | Descrição | Critério de aceitação (mensurável) |
|---|---|---|---|
| RNF-01 | Produto — desempenho | Listar as próximas sessões (RF-06) deve ser rápido mesmo com muitos dados. | Com 1.000 sessões cadastradas, RF-06 responde em **menos de 200 ms**, medido por teste automatizado. |
| RNF-02 | Produto — manutenibilidade | A forma de guardar os dados deve poder ser trocada sem mudar as regras de negócio. | Nenhuma classe fora do pacote `repositorio` acessa as coleções de dados diretamente; verificado na revisão de cada PR. Trocar a implementação em memória por outra exige mudar **0** classes de `servico`. |
| RNF-03 | Organizacional — qualidade | O código precisa estar testado e padronizado antes de integrar. | `mvn verify` passa no CI com **0** violações do Checkstyle e **100%** dos testes passando; cobertura das classes de `servico` de pelo menos **70%**. |
| RNF-04 | Organizacional — ambiente | O sistema roda com ferramentas gratuitas e um único comando. | Em uma máquina com Java 21 e Maven, `mvn package` gera o executável sem nenhuma configuração extra. |
| RNF-05 | Externo — privacidade | O sistema não guarda dados pessoais além do nome do jogador. | Nenhum campo de telefone, e-mail ou documento existe no modelo de dados. |

## Dependências entre requisitos

- RF-03 depende de RF-01 (só existe jogador dentro de campanha).
- RF-04 e RF-07 estão ligados: todo agendamento dispara o aviso.
- RF-05 depende de RF-03 e RF-04.
- RNF-01 e RNF-02 orientam a escolha da arquitetura (ver [ADR-001](../docs/adr/ADR-001-arquitetura-em-camadas.md)).
