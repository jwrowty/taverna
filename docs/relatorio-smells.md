# Relatório de smells

Análise do código gerado pelo agente, usando os maus cheiros de Sommerville (2019, cap. 9): código duplicado, métodos longos, comandos `switch`, aglomeração de dados e generalidade especulativa.

## Smells encontrados

| # | Smell | Onde | Gerado pelo agente? | Por que é um problema | Ação |
|---|---|---|---|---|---|
| 1 | Generalidade especulativa | `MenuConsole`: construtor que aceitava serviços `null` e checagens `if (campanhaService == null)` | Sim (H1) | Código existindo só para um caso que não deveria acontecer; espalha verificações e esconde erro de configuração até a execução | **Refatorado** (ver abaixo) |
| 2 | Comando `switch` | `MenuConsole.executar()`: `switch` com uma opção por história | Sim (H1, cresceu na H2 e H3) | Cresce a cada história nova e concentra todas as opções num lugar só | **Mantido**: com 4 opções ainda é legível; trocar por um mapa de comandos seria generalidade especulativa para o tamanho atual. Registrado como ponto de atenção |
| 3 | Classe de dados com mutação aberta | `Campanha.adicionarJogador()` é público | Sim (H2) | Qualquer classe pode adicionar jogador sem passar pelas regras do `CampanhaService` (limite, repetido) | **Mantido** com registro: hoje só o serviço chama; corrigir exigiria reorganizar o modelo, fora do prazo |
| 4 | Dependência implícita do armazenamento em memória | `CampanhaService.adicionarJogador()` altera a campanha sem chamar `salvar()` | Sim (H2) | Funciona só porque o repositório em memória devolve o mesmo objeto; com banco de dados a mudança se perderia (RNF-02) | **Mantido** com registro no PR #4 |

## Refatoração realizada

- **Smell tratado:** nº 1, generalidade especulativa no `MenuConsole`.
- **Antes:** dois construtores, um deles passando `null` para o serviço, e checagens de `null` em cada opção do menu.
- **Depois:** um único construtor que exige os serviços; as checagens de `null` foram removidas. Nos testes, mudou só a forma de criar o menu; nenhuma asserção mudou.
- **Testes depois da refatoração:** `mvn clean verify` passando, com a mesma quantidade de testes de antes (ver CI do PR do item 5).

## Debate: duplicar é mau cheiro?

Nem sempre. Duplicação é mau cheiro quando a mesma **regra** aparece em dois lugares e pode mudar de um lado só (por exemplo, a validação de nome vazio repetida em `cadastrarCampanha` e `adicionarJogador`, que hoje são regras diferentes e por isso ficaram separadas). Já nos testes, repetir a preparação de dados deixa cada teste legível por conta própria; ali preferimos clareza a eliminar toda repetição, extraindo só o que se repete muito (os métodos auxiliares `criarCampanha` e `buscarCampanha`).