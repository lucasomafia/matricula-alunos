# 🎓 Sistema de Matrículas 👨‍💻

> [!NOTE]
> Sistema web para informatizar as matrículas de uma universidade: a secretaria gera o currículo do semestre, alunos se matriculam em disciplinas dentro do período de matrículas, professores consultam seus alunos e o sistema de cobranças é notificado a cada inscrição.

---

## 📚 Índice
- [Sobre o Projeto](#-sobre-o-projeto)
- [Modelo de Análise](#-modelo-de-análise)
  - [Diagrama de Casos de Uso](#diagrama-de-casos-de-uso)
  - [Histórias de Usuário](#histórias-de-usuário)

---

## 📝 Sobre o Projeto
Uma universidade pretende informatizar seu sistema de matrículas. A secretaria gera o currículo para cada semestre e mantém as informações sobre disciplinas, professores e alunos. Cada curso tem um nome, um número de créditos e é constituído por diversas disciplinas.

Regras principais:
- O aluno pode se matricular em **4 disciplinas obrigatórias (1ª opção)** e **2 optativas (alternativas)**.
- Matrículas e cancelamentos só acontecem **durante o período de matrículas**.
- Uma disciplina só fica **ativa** se tiver **pelo menos 3 alunos** ao final do período; caso contrário é **cancelada**.
- Cada disciplina aceita **no máximo 60 alunos**; ao atingir esse número as inscrições são encerradas.
- Após a inscrição do aluno, o **sistema de cobranças é notificado**.
- Professores consultam os alunos matriculados em cada disciplina.
- Todos os usuários fazem **login com usuário e senha**.

---

## 🔎 Modelo de Análise

### Diagrama de Casos de Uso
Fonte PlantUML: [`docs/diagramas/caso-de-uso.puml`](docs/diagramas/caso-de-uso.puml)

```mermaid
flowchart LR
    U([Usuário])
    A([Aluno])
    P([Professor])
    S([Secretaria])
    C([Sistema de Cobranças])
    A -.é um.-> U
    P -.é um.-> U
    S -.é um.-> U
    subgraph Sistema de Matrículas
      UC01((UC01 Efetuar login))
      UC02((UC02 Manter cursos))
      UC03((UC03 Manter disciplinas))
      UC04((UC04 Manter professores))
      UC05((UC05 Manter alunos))
      UC06((UC06 Gerar currículo do semestre))
      UC07((UC07 Abrir período de matrículas))
      UC08((UC08 Encerrar período de matrículas))
      UC09((UC09 Matricular-se em disciplina))
      UC10((UC10 Cancelar matrícula))
      UC11((UC11 Consultar minhas matrículas))
      UC12((UC12 Consultar alunos da disciplina))
      UC13((UC13 Notificar sistema de cobranças))
      UC14((UC14 Verificar vagas - máx. 60))
    end
    U --> UC01
    S --> UC02 & UC03 & UC04 & UC05 & UC06 & UC07 & UC08
    A --> UC09 & UC10 & UC11
    P --> UC12
    UC09 -.include.-> UC14
    UC09 -.include.-> UC13
    UC10 -.include.-> UC13
    UC08 -.include.-> UC13
    UC13 --> C
```

### Histórias de Usuário
Versão completa com critérios de aceitação: [`docs/historias-de-usuario.md`](docs/historias-de-usuario.md)

| ID | História |
|----|----------|
| US01 | Como **usuário** (aluno, professor ou secretaria), quero **entrar no sistema com usuário e senha**, para que somente pessoas autorizadas acessem suas funcionalidades. |
| US02 | Como **secretaria**, quero **manter cursos** (nome e créditos), para manter a estrutura acadêmica atualizada. |
| US03 | Como **secretaria**, quero **manter disciplinas** (nome, créditos, curso, professor e valor), para que possam ser oferecidas nos semestres. |
| US04 | Como **secretaria**, quero **manter professores** com login e senha, para que eles possam acessar o sistema. |
| US05 | Como **secretaria**, quero **manter alunos** com login e senha, vinculados a um curso, para que eles possam se matricular. |
| US06 | Como **secretaria**, quero **gerar o currículo de cada semestre** escolhendo as disciplinas oferecidas, para definir o que os alunos podem cursar. |
| US07 | Como **secretaria**, quero **definir e abrir o período de matrículas**, para que os alunos só se matriculem dentro do prazo. |
| US08 | Como **secretaria**, quero **encerrar o período de matrículas**, para que disciplinas com ≥ 3 alunos fiquem ativas e as demais sejam canceladas. |
| US09 | Como **aluno**, quero **me matricular em até 4 obrigatórias e 2 optativas** durante o período, para montar meu semestre. |
| US10 | Como **aluno**, quero **cancelar matrículas** enquanto o período estiver aberto, para ajustar minhas escolhas. |
| US11 | Como **aluno**, quero **ver minhas matrículas e o valor do semestre**, para acompanhar o que será cobrado. |
| US12 | Como **professor**, quero **ver os alunos matriculados em cada disciplina que leciono**, para me preparar para as aulas. |
| US13 | Como **sistema de cobranças**, quero **ser notificado quando um aluno se inscreve em um semestre**, para cobrá-lo pelas disciplinas. |
