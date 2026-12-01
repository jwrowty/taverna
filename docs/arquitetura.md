# Arquitetura — Taverna

Estilo: **camadas** (decisão em [ADR-001](adr/ADR-001-arquitetura-em-camadas.md)).

## Diagrama de blocos

```mermaid
flowchart TB
    U([Mestre / jogador]) --> A

    subgraph A[apresentacao]
        Menu[MenuConsole]
        Aviso[AvisoConsole<br/>ouvinte do Observer]
    end

    subgraph S[servico]
        CS[CampanhaService]
        SS[SessaoService]
        O{{OuvinteDeSessao<br/>interface}}
    end

    subgraph R[repositorio]
        CR[[CampanhaRepositorio]]
        SR[[SessaoRepositorio]]
        Mem[(Implementação<br/>em memória)]
    end

    M[modelo<br/>Campanha, Jogador, Sessao, Presenca]

    Menu --> CS
    Menu --> SS
    SS -- notifica --> O
    Aviso -. implementa .-> O
    CS --> CR
    SS --> SR
    SS --> CR
    CR --> Mem
    SR --> Mem

    S -. usa .-> M
    R -. usa .-> M
```

**Regra:** as setas só descem. `apresentacao` nunca fala direto com `repositorio`.

## O que o diagrama não diz

- **Ordem e tempo:** não mostra em que ordem as chamadas acontecem (por exemplo, que o aviso só sai depois de a sessão ser salva).
- **Erros:** não mostra o que acontece quando uma validação falha, nem como o erro chega ao usuário.
- **Dados:** não mostra quais campos cada classe tem, nem as regras (limite de jogadores, uma sessão por dia).
- **Ambiente:** não mostra que tudo roda num único processo, em memória, e que os dados somem ao fechar o programa.
- **Desempenho:** não mostra o custo de atravessar as camadas, nem o limite de 200 ms do RNF-01.
- **Testes e CI:** não mostra que o `Clock` é injetado para testar datas, nem o que o CI verifica.
