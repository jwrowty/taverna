# Mini-spec — do ticket vago ao ticket pronto para o agente

## Ticket original (vago)

> "Marcar sessão de RPG."

Esse ticket deixa em aberto: marcar para quem? Pode ser no passado? Duas sessões no mesmo dia? O que acontece com os jogadores? Um agente (ou uma pessoa) tende a implementar a versão mais simples, que provavelmente está errada.

## Ticket reescrito

**Título:** Agendar sessão de uma campanha (RF-04, RF-07)

**Objetivo e para quem:** permitir que o **mestre** marque a data e a hora da próxima sessão de uma campanha, e que todos os jogadores daquela campanha sejam avisados.

**Critérios de aceitação (verificáveis):**
1. Dada uma campanha existente, agendar para uma data e hora **futuras** cria uma sessão com status `AGENDADA` e um ID único.
2. Agendar para uma data e hora **no passado** lança `IllegalArgumentException` com a mensagem "A sessão precisa ser no futuro" e nada é salvo.
3. Se a campanha **já tem** sessão no mesmo dia, o agendamento é recusado com a mensagem "Já existe sessão neste dia".
4. ID de campanha inexistente gera erro "Campanha não encontrada".
5. Depois de agendar, **cada jogador** da campanha recebe exatamente um aviso (RF-07). Campanha sem jogadores: nenhum aviso, sem erro.

**RNF mensurável:** com 1.000 sessões já cadastradas, agendar uma nova (incluindo a checagem de conflito de dia) leva **menos de 200 ms** (ligado ao RNF-01).

**Contexto de arquitetura:**
- Arquitetura em camadas (ADR-001): `apresentacao` → `servico` → `repositorio`.
- A regra fica em `SessaoService.agendar(...)`; o acesso aos dados só pelo `SessaoRepositorio`.
- O aviso aos jogadores usa o padrão **Observer**: `SessaoService` notifica os `OuvinteDeSessao` registrados; não chama o console diretamente.
- A data "agora" vem de um `java.time.Clock` injetado, para os testes controlarem o tempo.

**Armadilha:**
Comparar datas com `LocalDateTime.now()` direto dentro do serviço. Os testes passam hoje e quebram amanhã (ou dependem do horário em que rodam). Use o `Clock` injetado. Outra armadilha: considerar "mesmo dia" comparando data **e hora**; o conflito é só pela **data** (`toLocalDate()`).
