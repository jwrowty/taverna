# ADR-001: Arquitetura em camadas com repositório atrás de interfaces

- **Status:** aceito
- **Data:** 30/11/2026
- **Responsável:** Jhony Wesley Francisco (arquiteto técnico)

## Contexto

Respostas às questões da Figura 6.2 (Sommerville, 2019, p. 150):

- **Existe uma arquitetura genérica que sirva de modelo?** Sim: é um sistema de cadastro e consulta, um caso típico de camadas (apresentação, regras, dados).
- **Como o sistema será distribuído?** Não será. É uma aplicação única, de console, rodando numa máquina.
- **Que estilos são apropriados?** Camadas ou MVC. Cliente-servidor e repositório central não se justificam sem rede; duto e filtro não serve para um sistema interativo.
- **Como será decomposto em módulos?** Por responsabilidade: interface com o usuário, regras de negócio, acesso aos dados e modelo.
- **Como será documentado?** Este ADR e o diagrama em [docs/arquitetura.md](../arquitetura.md).

**Pressupostos e restrições:**
- Projeto individual, com poucos dias de prazo (entrega em 03/12/2026).
- Java 21 e Maven; dados em memória nesta versão.
- O código será escrito com ajuda de um agente de IA, então a regra de arquitetura precisa ser simples e fácil de verificar na revisão.

## Decisão

Usar **arquitetura em camadas** com quatro pacotes:

1. `apresentacao` — menu de console; só conversa com `servico`.
2. `servico` — regras de negócio (validações, conflito de datas, presença).
3. `repositorio` — interfaces (`CampanhaRepositorio`, `SessaoRepositorio`) e a implementação em memória.
4. `modelo` — classes de dados (`Campanha`, `Jogador`, `Sessao`, `Presenca`).

Regra: **cada camada só chama a camada imediatamente abaixo**, e **nenhum acesso aos dados acontece fora do pacote `repositorio`**.

### RNF atendidos

- **RNF-02 (manutenibilidade):** como o serviço depende só das interfaces de repositório, dá para trocar o armazenamento em memória por arquivo ou banco sem mexer em `servico`.
- **RNF-03 (qualidade):** a camada de serviço não depende do console nem do armazenamento real, então é fácil testar com JUnit usando repositórios em memória.

### Padrão de projeto pretendido: Observer

- **Problema:** quando uma sessão é agendada, os jogadores precisam ser avisados (RF-05). Se `SessaoService` chamar o console diretamente, a regra de negócio fica presa à interface e não dá para testar o aviso nem trocar o canal (console hoje, talvez e-mail no futuro).
- **Solução:** `SessaoService` mantém uma lista de `OuvinteDeSessao` e chama `sessaoAgendada(sessao)` em cada um. O aviso no console é só um ouvinte; nos testes, um ouvinte falso conta as notificações.
- **Consequência:** serviço e interface ficam desacoplados e o aviso é testável. Em troca, o fluxo fica menos óbvio de ler (a chamada "some" numa lista de ouvintes) e é preciso lembrar de registrar o ouvinte na inicialização.

## Alternativas consideradas

| Alternativa | Por que não foi escolhida |
|---|---|
| **Tudo numa classe só** (menu, regras e dados juntos) | Mais rápido de escrever, mas viola o RNF-02 (trocar o armazenamento exigiria mexer nas regras) e dificulta testar as regras sem o console (RNF-03). |
| **MVC** | Serve para várias formas de visualizar os mesmos dados (Sommerville, 2019, Fig. 6.5). Aqui há uma única interface de console, então o controlador seria código a mais sem ganho. |
| **Cliente-servidor (API REST + cliente)** | Exigiria servidor, rede e mais dependências; não cabe no prazo e traz ponto único de falha e dependência da rede sem necessidade (Sommerville, 2019, Fig. 6.13). |
| **Camadas** ✅ | Separa interface, regras e dados com pouco código e permite testar o serviço sozinho. Escolhida. |

## Consequências

**Positivas**
- Separação clara de responsabilidades; cada camada pode ser testada sozinha.
- Regra fácil de checar na revisão de PR e de passar ao agente de IA.

**Desvantagem do estilo e mitigação**
- O livro aponta que camadas **custam desempenho**, porque cada pedido atravessa várias camadas, e que **separar as camadas de forma limpa é difícil** (Sommerville, 2019, p. 157).
- **Mitigação do desempenho:** o sistema tem só três camadas finas e os dados ficam em memória. O RNF-01 (menos de 200 ms com 1.000 sessões) é verificado por um teste automatizado; se falhar, o repositório passa a indexar sessões por campanha.
- **Mitigação da separação:** a regra "nenhum acesso aos dados fora de `repositorio`" está nas instruções do agente e é item obrigatório do parecer do agente revisor e da minha revisão de PR.

**Riscos aceitos**
- Para um sistema tão pequeno, camadas geram algumas classes a mais. Aceito, porque o ganho em teste e manutenção compensa.
