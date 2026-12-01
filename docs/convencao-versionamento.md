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
- Toda fusão na `main` é por **pull request**.
- O PR precisa de: (a) CI verde, (b) parecer do **agente revisor** anexado como comentário, (c) **aprovação humana minha**, depois de ler o diff e o parecer.
- **Quem integra:** só eu clico em "Merge". O agente nunca faz merge.
- Tipo de merge: **squash**, para manter um commit por tarefa na `main`.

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
