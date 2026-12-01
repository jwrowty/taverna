# Requisitos — Taverna

Cada requisito tem um identificador e um critério de aceitação verificável. Os testes levam o ID no nome (ex.: `rf04_deveRecusarSessaoNoPassado`), para seguir RF → teste → código.

## Requisitos funcionais (RF)

| ID | Descrição | Entradas | Saída / exceções | Critério de aceitação |
|---|---|---|---|---|
| RF-01 | Cadastrar campanha | nome, sistema de RPG, nome do mestre, número máximo de jogadores (1 a 8) | campanha criada com ID; erro se nome vazio ou limite fora de 1 a 8 | Ao cadastrar "Astravia / Daggerheart / Jhony / 5", a campanha aparece na listagem com 0 jogadores. Nome vazio ou limite 0 ou 9 gera erro e nada é salvo. |
| RF-02 | Listar campanhas | — | lista com nome, sistema e quantidade de jogadores | Com 2 campanhas cadastradas, a listagem mostra as 2, em ordem alfabética. Sem campanhas, mostra "Nenhuma campanha cadastrada". |
| RF-03 | Adicionar jogador a uma campanha | ID da campanha, nome do jogador | jogador vinculado; erro se campanha cheia, inexistente ou jogador repetido | Numa campanha com limite 2 e 2 jogadores, adicionar um terceiro gera "Campanha cheia". Nome repetido na mesma campanha gera "Jogador já está na campanha". ID inexistente gera "Campanha não encontrada". |
| RF-04 | Agendar sessão | ID da campanha, data e hora | sessão criada; erro se data no passado, campanha inexistente ou já houver sessão da mesma campanha no mesmo dia | Agendar para amanhã às 19h cria a sessão. Agendar para ontem gera "A sessão precisa ser no futuro". Segunda sessão no mesmo dia gera "Já existe sessão neste dia". |
| RF-05 | Avisar jogadores quando uma sessão é agendada | (disparado por RF-04) | um aviso por jogador da campanha | Ao agendar sessão numa campanha com 3 jogadores, saem exatamente 3 avisos. Campanha sem jogadores: nenhum aviso e nenhum erro. |
| RF-06 | Confirmar ou recusar presença | ID da sessão, nome do jogador, resposta (vai / não vai) | presença registrada e alterável; erro se o jogador não é da campanha | Jogador da campanha confirma e aparece em "confirmados". Ao mudar para "não vai", sai de "confirmados". Jogador de fora gera erro. |

## Requisitos não funcionais (RNF)

| ID | Tipo | Descrição | Critério de aceitação (mensurável) |
|---|---|---|---|
| RNF-01 | Produto — desempenho | Agendar sessão (RF-04) continua rápido mesmo com muitas sessões guardadas, apesar da checagem de conflito. | Com **1.000** sessões já cadastradas, agendar uma nova leva **menos de 200 ms**, medido por teste automatizado. |
| RNF-02 | Produto — manutenibilidade | A forma de guardar os dados pode ser trocada sem mudar as regras de negócio. | Nenhuma classe fora do pacote `repositorio` acessa as coleções de dados; `servico` só usa as **interfaces** de repositório. Verificado na autorrevisão de cada PR. |
| RNF-03 | Organizacional — qualidade | O código é testado e padronizado antes de integrar. | `mvn verify` passa no CI com **0** violações do Checkstyle e **100%** dos testes passando. |
| RNF-04 | Organizacional — ambiente | O sistema roda com ferramentas gratuitas e um único comando. | Com Java 21 e Maven instalados, os comandos do README compilam e executam o sistema sem configuração extra. |
| RNF-05 | Externo — privacidade | O sistema não guarda dados pessoais além do nome do jogador. | O modelo `Jogador` não tem campos de telefone, e-mail ou documento. |

## Dependências entre requisitos

- RF-03 depende de RF-01 (só existe jogador dentro de campanha).
- RF-04 e RF-05 estão ligados: todo agendamento dispara o aviso.
- RF-06 depende de RF-03 e RF-04.
- RNF-01 e RNF-02 orientam a arquitetura (ver [ADR-001](../docs/adr/ADR-001-arquitetura-em-camadas.md)).
