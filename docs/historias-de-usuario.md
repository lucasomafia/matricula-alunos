# Histórias de Usuário — Sistema de Matrículas

| ID | Ator | História | Caso de uso |
|----|------|----------|-------------|
| US01 | Usuário | Como **usuário** (aluno, professor ou secretaria), quero **entrar no sistema com usuário e senha**, para que **somente pessoas autorizadas acessem suas funcionalidades**. | UC01 |
| US02 | Secretaria | Como **secretaria**, quero **cadastrar, editar, listar e remover cursos** (nome e número de créditos), para **manter a estrutura acadêmica atualizada**. | UC02 |
| US03 | Secretaria | Como **secretaria**, quero **manter as disciplinas** (nome, créditos, curso, professor e valor), para que **elas possam ser oferecidas nos semestres**. | UC03 |
| US04 | Secretaria | Como **secretaria**, quero **manter os professores** com login e senha, para que **eles possam acessar o sistema**. | UC04 |
| US05 | Secretaria | Como **secretaria**, quero **manter os alunos** com login e senha, vinculados a um curso, para que **eles possam se matricular**. | UC05 |
| US06 | Secretaria | Como **secretaria**, quero **gerar o currículo de cada semestre** escolhendo as disciplinas oferecidas, para **definir o que os alunos podem cursar**. | UC06 |
| US07 | Secretaria | Como **secretaria**, quero **definir e abrir o período de matrículas** (data de início e fim), para que **os alunos só se matriculem dentro desse prazo**. | UC07 |
| US08 | Secretaria | Como **secretaria**, quero **encerrar o período de matrículas**, para que **disciplinas com pelo menos 3 alunos fiquem ativas e as demais sejam canceladas automaticamente**. | UC08 |
| US09 | Aluno | Como **aluno**, quero **me matricular em até 4 disciplinas obrigatórias (1ª opção) e até 2 optativas (alternativas)**, durante o período de matrículas, para **montar meu semestre**. | UC09, UC14 |
| US10 | Aluno | Como **aluno**, quero **cancelar matrículas feitas anteriormente** enquanto o período estiver aberto, para **ajustar minhas escolhas**. | UC10 |
| US11 | Aluno | Como **aluno**, quero **ver minhas matrículas e o valor do semestre**, para **acompanhar o que será cobrado**. | UC11 |
| US12 | Professor | Como **professor**, quero **ver os alunos matriculados em cada disciplina que leciono**, para **me preparar para as aulas**. | UC12 |
| US13 | Sistema de Cobranças | Como **sistema de cobranças**, quero **ser notificado sempre que um aluno se inscrever (ou alterar a inscrição) em um semestre**, para **cobrar o aluno pelas disciplinas daquele semestre**. | UC13 |

## Critérios de aceitação

**US01 — Login**
- Usuário e senha obrigatórios; senha armazenada com hash (BCrypt).
- Login inválido retorna mensagem de erro e não dá acesso.
- Cada perfil (ALUNO, PROFESSOR, SECRETARIA) só acessa suas próprias funcionalidades.

**US06/US07 — Currículo e período**
- Um currículo pertence a um semestre (ex.: `2027/1`) e contém as disciplinas oferecidas.
- O período de matrículas tem data de início e fim; fora desse intervalo não é possível matricular nem cancelar.

**US08 — Encerramento**
- Ao encerrar, disciplina com **≥ 3** alunos inscritos → `ATIVA` (vai ocorrer no semestre seguinte).
- Disciplina com **< 3** alunos → `CANCELADA`; as matrículas nela são canceladas.
- O sistema de cobranças é notificado com os valores atualizados de cada aluno afetado.

**US09 — Matrícula**
- Máximo de **4 obrigatórias** e **2 optativas** por aluno no semestre.
- Não é possível se matricular duas vezes na mesma disciplina.
- Máximo de **60 alunos** por disciplina; ao atingir 60, as inscrições daquela disciplina são **encerradas**.
- Só é possível se matricular em disciplina do currículo com período aberto.
- Após a inscrição, o sistema de cobranças é notificado.

**US10 — Cancelamento**
- Só dentro do período de matrículas.
- Se a disciplina estava com inscrições encerradas (60), ela volta a aceitar inscrições.
- O sistema de cobranças é notificado com o novo valor.

**US12 — Professor**
- O professor vê apenas as disciplinas em que leciona e os alunos com matrícula ativa nelas.
