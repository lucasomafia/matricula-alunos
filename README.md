# 🎓 Sistema de Matrículas 👨‍💻

> [!NOTE]
> Sistema web que informatiza as matrículas de uma universidade: a secretaria gera o currículo do semestre e controla o período de matrículas, os alunos se matriculam em até 4 disciplinas obrigatórias e 2 optativas, os professores consultam seus alunos e o sistema de cobranças é notificado a cada inscrição.

---

## 🚧 Status do Projeto

![Versão](https://img.shields.io/badge/Versão-v1.0.0-blue?style=for-the-badge) ![Java](https://img.shields.io/badge/Java-25-007ec6?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.10-007ec6?style=for-the-badge&logo=springboot&logoColor=white) ![Maven](https://img.shields.io/badge/Maven-3.9-007ec6?style=for-the-badge&logo=apachemaven&logoColor=white) ![React](https://img.shields.io/badge/React-19-007ec6?style=for-the-badge&logo=react&logoColor=white) ![Vite](https://img.shields.io/badge/Vite-8-007ec6?style=for-the-badge&logo=vite&logoColor=white) ![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-007ec6?style=for-the-badge&logo=mongodb&logoColor=white)

---

## 📚 Índice
- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Modelo de Análise](#-modelo-de-análise)
  - [Diagrama de Casos de Uso](#diagrama-de-casos-de-uso)
  - [Histórias de Usuário](#histórias-de-usuário)
- [Projeto Estrutural](#-projeto-estrutural)
  - [Diagrama de Classes](#diagrama-de-classes)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura](#-arquitetura)
- [Instalação e Execução](#-instalação-e-execução)
  - [Pré-requisitos](#pré-requisitos)
  - [Variáveis de Ambiente](#-variáveis-de-ambiente)
  - [Instalação de Dependências](#-instalação-de-dependências)
  - [Banco de Dados (MongoDB Atlas)](#-banco-de-dados-mongodb-atlas)
  - [Como Executar a Aplicação](#-como-executar-a-aplicação)
- [Deploy](#-deploy)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Endpoints da API](#-endpoints-da-api)
- [Testes](#-testes)
- [Documentações utilizadas](#-documentações-utilizadas)
- [Autores](#-autores)
- [Licença](#-licença)

---

## 📝 Sobre o Projeto
Uma universidade pretende informatizar seu sistema de matrículas. A secretaria gera o currículo para cada semestre e mantém as informações sobre disciplinas, professores e alunos. Cada curso tem um nome, um número de créditos e é constituído por diversas disciplinas.

Regras atendidas pelo sistema:
- O aluno pode se matricular em **4 disciplinas obrigatórias (1ª opção)** e **2 optativas (alternativas)**.
- Matrículas e cancelamentos só acontecem **durante o período de matrículas** definido pela secretaria.
- Ao final do período, a disciplina com **pelo menos 3 alunos** fica **ativa**; as demais são **canceladas** (e as matrículas nelas também).
- Cada disciplina aceita **no máximo 60 alunos**; ao atingir esse número as inscrições são **encerradas** (reabrem se alguém cancelar dentro do período).
- Após a inscrição (ou alteração) do aluno, o **sistema de cobranças é notificado** com as disciplinas e o valor do semestre.
- Professores consultam os **alunos matriculados em cada disciplina** que lecionam.
- Todos os usuários entram com **login e senha** (senha armazenada com BCrypt).

---

## ✨ Funcionalidades Principais

- 🔐 **Autenticação:** login com usuário e senha para alunos, professores e secretaria (JWT), com acesso restrito por perfil.
- ⚙️ **Cadastros (secretaria):** cursos, disciplinas (com professor e valor), professores e alunos.
- 📅 **Currículo do semestre:** a secretaria escolhe as disciplinas oferecidas e define o período de matrículas; abre e encerra o período.
- 📝 **Matrícula (aluno):** matrícula em obrigatórias/optativas, cancelamento e acompanhamento do valor do semestre.
- 👩‍🏫 **Consulta (professor):** lista de alunos matriculados por disciplina e semestre.
- 📨 **Integração com cobranças:** notificação registrada a cada inscrição, cancelamento ou encerramento do período.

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

---

## 🧱 Projeto Estrutural

### Diagrama de Classes
Fonte PlantUML: [`docs/diagramas/classes.puml`](docs/diagramas/classes.puml)

```mermaid
classDiagram
    direction LR
    class Perfil {
      <<enumeration>>
      ALUNO
      PROFESSOR
      SECRETARIA
    }
    class Usuario {
      <<abstract>>
      -String id
      -String nome
      -String login
      -String senha
      +getPerfil() Perfil
    }
    class Aluno {
      -String matricula
      -String cursoId
    }
    class Professor
    class Secretario
    class Curso {
      -String id
      -String nome
      -int creditos
    }
    class Disciplina {
      -String id
      -String codigo
      -String nome
      -int creditos
      -double valor
      -String cursoId
      -String professorId
    }
    class Curriculo {
      -String id
      -String semestre
      -PeriodoMatricula periodoMatricula
      -StatusCurriculo status
      -List~OfertaDisciplina~ ofertas
      -Long versao
      +periodoAberto(LocalDate hoje) boolean
      +buscarOferta(String disciplinaId) Optional~OfertaDisciplina~
    }
    class PeriodoMatricula {
      -LocalDate inicio
      -LocalDate fim
      +contem(LocalDate data) boolean
    }
    class OfertaDisciplina {
      +int MIN_ALUNOS = 3$
      +int MAX_ALUNOS = 60$
      -String disciplinaId
      -StatusOferta status
      -int inscritos
      +temVaga() boolean
      +registrarInscricao() void
      +registrarCancelamento() void
      +encerrarPeriodo() void
    }
    class StatusCurriculo {
      <<enumeration>>
      EM_PREPARACAO
      MATRICULAS_ABERTAS
      MATRICULAS_ENCERRADAS
    }
    class StatusOferta {
      <<enumeration>>
      ABERTA
      INSCRICOES_ENCERRADAS
      ATIVA
      CANCELADA
    }
    class Matricula {
      -String id
      -String alunoId
      -String curriculoId
      -String disciplinaId
      -TipoMatricula tipo
      -StatusMatricula status
      -LocalDateTime dataHora
      +cancelar() void
    }
    class TipoMatricula {
      <<enumeration>>
      OBRIGATORIA (limite 4)
      OPTATIVA (limite 2)
    }
    class StatusMatricula {
      <<enumeration>>
      ATIVA
      CANCELADA
    }
    class NotificacaoCobranca {
      -String id
      -String alunoId
      -String nomeAluno
      -String curriculoId
      -String semestre
      -List~ItemCobranca~ itens
      -double valorTotal
      -LocalDateTime dataHora
    }
    class ItemCobranca {
      -String disciplinaId
      -String nomeDisciplina
      -double valor
    }
    class SistemaCobranca {
      <<interface>>
      +notificar(Aluno, Curriculo, List~Matricula~) NotificacaoCobranca
    }
    class MatriculaService {
      +matricular(alunoId, disciplinaId, tipo) Matricula
      +cancelar(alunoId, matriculaId) void
      +listarDoAluno(alunoId, curriculoId) List~Matricula~
      +listarAlunosDaDisciplina(professorId, curriculoId, disciplinaId) List~Aluno~
    }
    class CurriculoService {
      +gerar(semestre, disciplinaIds, inicio, fim) Curriculo
      +abrirPeriodo(id) Curriculo
      +encerrarPeriodo(id) Curriculo
    }

    Usuario <|-- Aluno
    Usuario <|-- Professor
    Usuario <|-- Secretario
    Usuario ..> Perfil
    Curso "1" o-- "*" Disciplina : constituído por
    Aluno "*" --> "1" Curso
    Professor "0..1" <-- "*" Disciplina : leciona
    Curriculo *-- "1" PeriodoMatricula
    Curriculo *-- "*" OfertaDisciplina
    Curriculo ..> StatusCurriculo
    OfertaDisciplina --> "1" Disciplina
    OfertaDisciplina ..> StatusOferta
    Matricula "*" --> "1" Aluno
    Matricula "*" --> "1" Curriculo
    Matricula "*" --> "1" Disciplina
    Matricula ..> TipoMatricula
    Matricula ..> StatusMatricula
    NotificacaoCobranca *-- "*" ItemCobranca
    MatriculaService --> SistemaCobranca : notifica
    CurriculoService --> SistemaCobranca : notifica
    SistemaCobranca ..> NotificacaoCobranca : cria
```

O código em [`backend/src/main/java/com/universidade/matriculas`](backend/src/main/java/com/universidade/matriculas) segue o diagrama: cada classe do pacote `model` corresponde a uma classe do diagrama (documentos do MongoDB), e os métodos de `service` implementam as operações modeladas.

---

## 🛠 Tecnologias Utilizadas

### 💻 Front-end
* **Biblioteca:** React 19
* **Linguagem:** JavaScript (ES6+)
* **Estilização:** CSS simples
* **Gerenciamento de Estado:** `useState` / `useEffect`
* **Build Tool:** Vite 8

### 🖥️ Back-end
* **Linguagem/Runtime:** Java 25 (JDK 25)
* **Framework:** Spring Boot 4.0.10 (Spring Web MVC, Spring Security, Spring Data MongoDB, Bean Validation)
* **Banco de Dados:** MongoDB Atlas
* **Autenticação:** Spring Security + OAuth2 Resource Server (JWT HS256) e BCrypt
* **Build e dependências:** Apache Maven (Maven Wrapper incluso)

---

## 🏗 Arquitetura

Aplicação **cliente-servidor** em camadas:

- **Front-end (React + Vite):** SPA que guarda o token JWT no `localStorage` e consome a API REST. Mostra uma área diferente para cada perfil.
- **Back-end (Spring Boot)** organizado em camadas:
  - `controller` — endpoints REST, validação de entrada (DTOs) e autorização por perfil (`@PreAuthorize`).
  - `service` — regras de negócio (limites 4+2, máx. 60, mín. 3, período de matrículas).
  - `model` — documentos do MongoDB e regras do próprio domínio (`OfertaDisciplina`, `Curriculo`, `PeriodoMatricula`).
  - `repository` — acesso a dados com Spring Data MongoDB.
  - `security` / `config` — JWT, CORS, BCrypt e carga inicial do usuário da secretaria.
- **Sistema de cobranças:** representado pela interface `SistemaCobranca`; a implementação `SistemaCobrancaService` registra cada notificação na coleção `notificacoes_cobranca`, podendo ser trocada por uma integração real sem alterar as regras de matrícula.
- **Concorrência:** o `Curriculo` tem controle de versão otimista (`@Version`) para que duas matrículas simultâneas não ultrapassem o limite de 60 alunos.

Fontes PlantUML: [`arquitetura.puml`](docs/diagramas/arquitetura.puml) · [`sequencia-matricula.puml`](docs/diagramas/sequencia-matricula.puml)

```mermaid
flowchart LR
    U([Aluno / Professor / Secretaria]) --> F
    subgraph Navegador
      F[Front-end React + Vite]
    end
    subgraph Spring Boot
      S[security - JWT] --> C[controller]
      C --> SV[service]
      SV --> R[repository]
      SV --> M[model]
      SV --> IC{SistemaCobranca}
      IC --> SC[SistemaCobrancaService]
      SC --> R
    end
    F -- HTTP/JSON + Bearer JWT --> S
    R --> DB[(MongoDB Atlas)]
```

```mermaid
sequenceDiagram
    actor Aluno
    participant Tela as AreaAluno (React)
    participant Ctrl as AreaAlunoController
    participant Serv as MatriculaService
    participant Cur as Curriculo / OfertaDisciplina
    participant Repo as MatriculaRepository
    participant Cob as SistemaCobranca
    Aluno->>Tela: clica Obrigatória / Optativa
    Tela->>Ctrl: POST /api/aluno/matriculas (JWT)
    Ctrl->>Serv: matricular(alunoId, disciplinaId, tipo)
    Serv->>Cur: periodoAberto(hoje) e buscarOferta(disciplinaId)
    Serv->>Repo: matrículas ativas do aluno
    Serv->>Serv: valida repetida e limite 4 + 2
    Serv->>Cur: registrarInscricao() (60 => inscrições encerradas)
    Serv->>Repo: save(matricula)
    Serv->>Cob: notificar(aluno, curriculo, matriculas)
    Ctrl-->>Tela: 201 Created
```

---

## 🔧 Instalação e Execução

### Pré-requisitos
* **Java JDK 25**
* **Apache Maven 3.9+** (ou o wrapper `./mvnw` incluído)
* **Node.js 20+** e **npm**
* Um cluster no **MongoDB Atlas** (o plano gratuito M0 é suficiente)

---

### 🔑 Variáveis de Ambiente

#### 1 Back-end (Spring Boot)

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `MONGODB_URI` | Connection string do MongoDB Atlas. | `mongodb+srv://usuario:senha@cluster0.xxxxx.mongodb.net/matriculas` |
| `MONGODB_DATABASE` | Nome do banco. | `matriculas` |
| `SERVER_PORT` | Porta da API. | `8080` |
| `JWT_SECRET` | Chave de assinatura do token (mínimo 32 caracteres). | `uma-chave-longa-e-secreta-com-32-caracteres` |
| `JWT_EXPIRACAO_HORAS` | Validade do token. | `8` |
| `CORS_ORIGENS` | Origens do front-end permitidas (separadas por vírgula). | `http://localhost:5173` |
| `SEED_SECRETARIA_LOGIN` | Login do usuário da secretaria criado na primeira execução. | `secretaria` |
| `SEED_SECRETARIA_SENHA` | Senha desse usuário. | `secretaria123` |

#### 2 Front-end (React, Vite)

Crie `frontend/.env.local` (veja `frontend/.env.example`):

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `VITE_API_URL` | URL base da API. | `http://localhost:8080/api` |

---

### 📦 Instalação de Dependências

```bash
git clone https://github.com/lucasomafia/matricula-alunos.git
cd matricula-alunos
```

#### Front-end (React)
```bash
cd frontend
npm install
cd ..
```

#### Back-end (Spring Boot)
```bash
cd backend
./mvnw clean install
cd ..
```

---

### 💾 Banco de Dados (MongoDB Atlas)

1. Crie um cluster no [MongoDB Atlas](https://www.mongodb.com/atlas).
2. Em **Database Access**, crie um usuário e senha.
3. Em **Network Access**, libere o seu IP.
4. Em **Connect → Drivers**, copie a connection string e defina `MONGODB_URI`.

As coleções e índices são criados automaticamente na inicialização. Na primeira execução é criado o usuário da secretaria (`secretaria` / `secretaria123`, ou os valores de `SEED_SECRETARIA_*`).

> Para desenvolvimento sem Atlas também é possível usar um MongoDB local: `docker run -d --name mongo -p 27017:27017 mongo:7` (é o valor padrão de `MONGODB_URI`).

---

### ⚡ Como Executar a Aplicação

#### Terminal 1: Back-end (Spring Boot)
```bash
cd backend
export MONGODB_URI="mongodb+srv://usuario:senha@cluster0.xxxxx.mongodb.net/matriculas"
./mvnw spring-boot:run
```
🚀 *API disponível em **http://localhost:8080/api**.*

#### Terminal 2: Front-end (React, Vite)
```bash
cd frontend
npm run dev
```
🎨 *Front-end disponível em **http://localhost:5173**.*

#### Roteiro de uso
1. Entre como **secretaria** e cadastre cursos, professores, disciplinas e alunos.
2. Em **Currículos e Períodos**, gere o currículo do semestre com as disciplinas e as datas do período e clique em **Abrir período de matrículas**.
3. Entre como **aluno** e matricule-se (até 4 obrigatórias e 2 optativas). O valor do semestre é enviado ao sistema de cobranças.
4. Entre como **professor** e veja os alunos de cada disciplina.
5. Como **secretaria**, clique em **Encerrar período de matrículas**: disciplinas com 3+ alunos ficam **ATIVA** e as demais **CANCELADA**.
6. A aba **Cobranças** mostra todas as notificações enviadas.

---

## 🚀 Deploy

```bash
cd frontend && npm run build
cd ../backend && ./mvnw clean package
java -jar backend/target/matriculas-1.0.0.jar
```

Configure `MONGODB_URI`, `JWT_SECRET` e `CORS_ORIGENS` no provedor do back-end e `VITE_API_URL` no provedor do front-end (a pasta `frontend/dist` pode ser servida por qualquer servidor de arquivos estáticos).

---

## 📂 Estrutura de Pastas

```
.
├── README.md
├── docs
│   ├── historias-de-usuario.md          # Histórias de usuário e critérios de aceitação
│   └── diagramas                        # Fontes PlantUML
│       ├── caso-de-uso.puml
│       ├── classes.puml
│       ├── arquitetura.puml
│       └── sequencia-matricula.puml
├── backend                              # Spring Boot 4 + MongoDB
│   ├── pom.xml
│   ├── mvnw / mvnw.cmd
│   └── src
│       ├── main/java/com/universidade/matriculas
│       │   ├── config                   # Segurança, CORS, relógio e carga inicial
│       │   ├── controller               # Endpoints REST
│       │   ├── dto                      # Objetos de requisição e resposta
│       │   ├── exception                # Exceções e tratador global de erros
│       │   ├── model                    # Classes do diagrama de classes
│       │   ├── repository               # Spring Data MongoDB
│       │   ├── security                 # Geração e leitura do JWT
│       │   └── service                  # Regras de negócio
│       ├── main/resources/application.properties
│       └── test/java/...                # Testes unitários das regras
└── frontend                             # React + Vite
    ├── index.html
    ├── package.json
    └── src
        ├── api.js                       # Chamadas HTTP e sessão
        ├── App.jsx                      # Escolhe a área pelo perfil
        └── paginas
            ├── Login.jsx
            ├── AreaAluno.jsx
            ├── AreaProfessor.jsx
            ├── Secretaria.jsx
            └── secretaria               # Cursos, Disciplinas, Professores, Alunos, Currículos, Cobranças
```

---

## 🔌 Endpoints da API

| Método | Rota | Perfil | Descrição |
| :--- | :--- | :--- | :--- |
| POST | `/api/auth/login` | público | Login (retorna JWT) |
| GET | `/api/auth/me` | todos | Usuário logado |
| GET | `/api/cursos`, `/api/disciplinas`, `/api/curriculos` | todos | Consultas |
| POST/PUT/DELETE | `/api/cursos`, `/api/disciplinas` | SECRETARIA | Manter cursos e disciplinas |
| GET/POST/PUT/DELETE | `/api/professores`, `/api/alunos` | SECRETARIA | Manter professores e alunos |
| POST/PUT | `/api/curriculos` | SECRETARIA | Gerar/alterar currículo |
| POST | `/api/curriculos/{id}/abrir` · `/encerrar` | SECRETARIA | Abrir/encerrar período |
| GET | `/api/cobrancas` | SECRETARIA | Notificações ao sistema de cobranças |
| GET/POST | `/api/aluno/matriculas` | ALUNO | Listar / matricular |
| DELETE | `/api/aluno/matriculas/{id}` | ALUNO | Cancelar matrícula |
| GET | `/api/aluno/cobranca?curriculoId=` | ALUNO | Valor do semestre |
| GET | `/api/professor/disciplinas` | PROFESSOR | Disciplinas que leciona |
| GET | `/api/professor/disciplinas/{id}/alunos?curriculoId=` | PROFESSOR | Alunos matriculados |

---

## 🧪 Testes

Testes unitários (JUnit 5 + Mockito) cobrindo as regras: limite de 4 obrigatórias e 2 optativas, matrícula repetida, máximo de 60 alunos, reabertura ao cancelar, mínimo de 3 alunos no encerramento e validação do período.

```bash
cd backend
./mvnw test
```

---

## 🔗 Documentações utilizadas

* [Spring Boot](https://docs.spring.io/spring-boot/index.html)
* [Spring Data MongoDB](https://docs.spring.io/spring-data/mongodb/reference/)
* [Spring Security – OAuth2 Resource Server JWT](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html)
* [MongoDB Atlas](https://www.mongodb.com/docs/atlas/)
* [React](https://react.dev/)
* [Vite](https://vite.dev/)
* [PlantUML](https://plantuml.com/) e [Mermaid](https://mermaid.js.org/)

---

## 👥 Autores

| Nome | GitHub |
| :--- | :--- |
| Lucas | [@lucasomafia](https://github.com/lucasomafia) |

---

## 📄 Licença

Projeto acadêmico desenvolvido para a disciplina de Laboratório de Desenvolvimento de Software.
