# Convenção de versionamento — Taverna

## As 4 regras

### 1. Repositório
- Fica no GitHub, em `github.com/jwrowty/taverna`.
- **Acesso:** eu (dono) e o professor (leitura; se o repositório for privado, adicionado como colaborador).
- A `main` é a **mainline**: só recebe código por pull request. Push direto na `main` fica bloqueado por regra de proteção de branch.

### 2. Branches
- **Uma branch por tarefa** do backlog, criada a partir da `main` atualizada.
- **Nome:** `tipo/numero-descricao-curta`, com tipos `feat` (história), `arq` (arquitetura), `docs` (documentação), `fix` (correção) e `refactor`.
  - Exemplos: `arq/1-estrutura-ci`, `feat/4-agendar-sessao`, `docs/6-readme-execucao`.
- Branches de entrega: `entrega-parcial-01`.
- **Commits:** mensagem curta no imperativo, com o número do item: `feat(#4): valida data no passado`.

### 3. Fusão (merge)
- Toda fusão na `main` é por **pull request** (exceto a configuração inicial).
- Sem colega para revisar, cada PR tem **autorrevisão registrada**:
  - **Descrição do PR** (modelo em `.github/pull_request_template.md`): RF/história ligado, como testei e checklist da definição de pronto marcado.
  - **Comentário meu no PR, antes do merge**, dizendo o que conferi e o que mudei depois de conferir (ou por que não mudei nada).
- Em **pelo menos um PR** (o da H3), o parecer do **agente revisor** é colado como comentário, com a minha decisão sobre cada apontamento: aceito ou rejeitado, e por quê.
- **Quem integra:** só eu clico em "Merge", com o CI verde. O agente nunca faz merge.
- Tipo de merge: **merge commit** (mantém no histórico o commit de teste antes do código, que é a evidência de TDD).

### 4. Teste e lint antes de integrar
- Localmente, antes de abrir o PR: `mvn verify`.
- No CI (GitHub Actions, em todo PR e push na `main`): compila, roda **todos os testes JUnit** e o **Checkstyle**. Falha em qualquer um bloqueia o merge.

## Se duas alterações mexem no mesmo trecho (conflito)

1. Atualizar a branch com a `main` (`git pull origin main` na branch da tarefa).
2. Resolver o conflito **à mão**, lendo as duas versões; nunca aceitar "tudo de um lado" sem entender.
3. Rodar `mvn verify` de novo antes de enviar.
4. Se o conflito envolver código gerado pelo agente, conferir de novo contra a spec, porque o agente não sabe da outra mudança.

## Se o build quebrar na `main`

"Nunca quebre a construção": consertar a `main` vem **antes** de qualquer outra tarefa.
1. Ver no Actions qual commit quebrou.
2. Se a correção for rápida (até ~15 min), abrir `fix/...` e corrigir por PR.
3. Se não, **reverter** o commit (`git revert`) por PR e reabrir a tarefa no backlog.
4. Registrar o que aconteceu no PR de correção.

## Responsabilidade pelo código integrado

**Regra:** quem aprova e faz o merge do PR (eu) responde pelo código integrado, inclusive pelo que foi escrito pelo agente. O agente propõe; a decisão e a responsabilidade são humanas.
