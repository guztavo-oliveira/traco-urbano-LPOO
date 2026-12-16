# 🖋️ Traço Urbano — Sistema de Gestão de Estúdio de Tatuagem e Piercing

> Aplicação de terminal em Java para gerenciar clientes, profissionais, procedimentos, agendamentos, sessões, orçamentos e retornos de um estúdio de tatuagem e piercing.

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)
![Console](https://img.shields.io/badge/interface-terminal-4EAA25?logo=gnubash&logoColor=white)
![Dependências](https://img.shields.io/badge/depend%C3%AAncias-externas%3A%20nenhuma-success)
![Persistência](https://img.shields.io/badge/persist%C3%AAncia-CSV-6DB33F?logo=files&logoColor=white)

Projeto acadêmico desenvolvido para a disciplina de **Linguagem de Programação Orientada a Objetos (LPOO)** do curso de **Tecnologia em Sistemas para Internet (SSI)** do **IFRS (Instituto Federal de Educação, Ciência e Tecnologia do Rio Grande do Sul)**

---

## 📖 Sobre o projeto

O **Traço Urbano** simula o dia a dia de um estúdio de tatuagem pelo terminal. Toda a interação acontece por menus numerados, com validação de entradas, regras de negócio no domínio e persistência automática em arquivos CSV na pasta `dados/`.

O foco do projeto é aplicar os pilares da orientação a objetos — **abstração, encapsulamento, herança e polimorfismo** — em um domínio realista, usando apenas a biblioteca padrão do Java (`java.time`, `java.nio.file`, `java.util`).

---

## ✨ Funcionalidades

### 👥 Cadastros
- **Clientes** com nome, CPF, telefone, e-mail e data de nascimento.
- **Profissionais** com especialidade, percentual de comissão e agenda própria.
- **Procedimentos** de três tipos:
  - **Tatuagem** — valor varia conforme tamanho e se é colorida.
  - **Piercing** — valor inclui a joia.
  - **Retoque** — descrição obrigatória.
- Validação de CPF, e-mail, telefone e duplicidade de CPF/nome.

### 📅 Agendamentos
- Realizar e cancelar agendamentos.
- **Detecção de conflito de horário** por profissional: intervalos que se sobrepõem são recusados.
- Consultar disponibilidade de um profissional para um período.
- Listar agendamentos e próximos atendimentos.

### 💉 Sessões
- Registrar a sessão realizada para um agendamento, com itens (procedimentos + quantidade), valor de materiais, desconto percentual e observações.
- Cálculo automático do **valor final** e da **comissão** do profissional.
- Cálculo da **data prevista de retorno** a partir do procedimento com maior prazo.
- Histórico de sessões por cliente e agenda de sessões por profissional.

### 🧾 Orçamentos
- Criar orçamento com itens e desconto percentual.
- Consultar, aprovar e recusar orçamentos.
- **Expiração automática**: orçamento pendente com validade ultrapassada passa a `VENCIDO` ao ser carregado ou antes de aprovar/recusar.
- Listar orçamentos pendentes e vencidos.

### 🔁 Retornos
- Agendar retorno vinculado a uma sessão.
- Consultar retornos pendentes e cancelar.

### 📊 Relatórios
- Histórico completo do cliente (sessões, itens e total gasto).
- Agenda de um profissional em uma data.
- Próximos atendimentos e tempo restante até a próxima sessão.
- Faturamento, comissão e líquido por profissional.
- Procedimentos mais realizados.
- Retornos pendentes e orçamentos pendentes/vencidos.

### 💾 Dados
- Carregamento automático dos CSVs na inicialização.
- Salvamento manual pelo menu **Dados do Sistema**.
- Recarga dos dados do disco sem reiniciar o programa.

---

## 🧮 Regras e cálculos

| Regra | Comportamento |
|---|---|
| Conflito de horário | Bloqueado quando há sobreposição de intervalos na agenda do profissional. |
| Agendamento no passado | Recusado para agendamentos e retornos. |
| CPF único | Não permite dois clientes ou dois profissionais com o mesmo CPF. |
| Valor da tatuagem | `valorBase × 1,30` se colorida; `valorBase` se monocromática. |
| Valor do piercing | `valorBase + valorJoia`. |
| Valor do retoque | `valorBase`. |
| Retorno previsto | Data da sessão + maior `diasParaRetorno` entre os itens (30 dias). |
| Valor final da sessão | `(procedimentos + materiais) − desconto%`. |
| Comissão | `valorFinal × percentualComissao%`. |
| Total do orçamento | `soma dos subtotais − desconto%`. |
| Validade do orçamento | `validade` não pode ser anterior à criação; vence quando `hoje > validade`. |
| Transições de status | Só orçamento `PENDENTE` pode ser aprovado, recusado ou alterado. |

---

## 🖥️ Menu principal

```text
========================================
              TRAÇO URBANO
       Sistema de Gestão do Estúdio
========================================
1. Cadastros
2. Agendamentos
3. Sessões
4. Orçamentos
5. Retornos
6. Listagens
7. Relatórios
8. Dados do Sistema
0. Sair
========================================
```

Datas são lidas e exibidas no formato `dd/MM/yyyy` e data/hora em `dd/MM/yyyy HH:mm`. Digitar `0` cancela a operação em andamento quando o prompt permite.

---

## 🗂️ Modelo de domínio

> Diagrama completo de classes, com atributos, métodos e serviços, em [`Diagrama.md`](Diagrama.md).

```mermaid
classDiagram
    class Pessoa {
        <<abstract>>
        -String id
        -String nome
        -String cpf
        -String telefone
        -String email
        +getId() String
    }

    class Cliente {
        -LocalDate dataNascimento
    }

    class Profissional {
        -String especialidade
        -double percentualComissao
        +calcularComissao(double) double
    }

    class Agenda {
        +adicionar(Agendavel)
        +remover(Agendavel)
        +verificarDisponibilidade(LocalDateTime, Duration) boolean
    }

    class Agendavel {
        <<interface>>
        +getInicio() LocalDateTime
        +getDuracao() Duration
        +cancelar() void
    }

    class Agendamento {
        -LocalDateTime inicio
        -Duration duracao
        -double valorCombinado
        -StatusAgendamento status
    }

    class Retorno {
        -LocalDateTime inicio
        -Duration duracao
        -StatusAgendamento status
    }

    class Procedimento {
        <<abstract>>
        -String nome
        -double valorBase
        -Duration duracaoEstimada
        +calcularValor() double
        +getDiasParaRetorno() int
        +getTipo() String
    }

    class Tatuagem {
        -double tamanhoCm
        -boolean colorida
    }

    class Piercing {
        -double valorJoia
    }

    class Retoque {
        -String descricao
    }

    class Sessao {
        -LocalDateTime realizadoEm
        -double valorMateriais
        -double descontoPercentual
        -String observacoes
        +getValorFinal() double
        +getComissao() double
        +getRetornoPrevisto() LocalDate
    }

    class ItemSessao {
        -int quantidade
        -double valorUnitario
    }

    class Orcamento {
        -LocalDate criadoEm
        -LocalDate validade
        -double descontoPercentual
        -StatusOrcamento status
        +verificarVencimento() void
        +getTotal() double
    }

    class ItemOrcamento {
        -int quantidade
        -double valorUnitario
    }

    Pessoa <|-- Cliente
    Pessoa <|-- Profissional
    Profissional *-- Agenda
    Agenda o-- Agendavel
    Agendavel <|.. Agendamento
    Agendavel <|.. Retorno
    Agendamento --> Cliente
    Agendamento --> Profissional
    Procedimento <|-- Tatuagem
    Procedimento <|-- Piercing
    Procedimento <|-- Retoque
    Sessao --> Agendamento
    Sessao *-- ItemSessao
    ItemSessao --> Procedimento
    Retorno --> Sessao
    Orcamento --> Cliente
    Orcamento *-- ItemOrcamento
    ItemOrcamento --> Procedimento

    Menu --> Estudio
    Menu --> Relatorios
    Menu --> LeitorTerminal
    Relatorios --> Estudio
    Estudio --> EstudioArquivo
```

**Estados**

- `StatusAgendamento`: `AGENDADO`, `CANCELADO`, `CONCLUIDO`.
- `StatusOrcamento`: `PENDENTE`, `APROVADO`, `RECUSADO`, `VENCIDO`.

---

## 📁 Estrutura do projeto

```text
traco-urbano-LPOO/
├── src/
│   └── tracoUrbanoLPOO/
│       ├── Main.java               # ponto de entrada
│       ├── Menu.java               # interface de terminal
│       ├── LeitorTerminal.java     # leitura e validação de entradas
│       ├── Estudio.java            # serviço / repositório em memória
│       ├── EstudioArquivo.java     # persistência em CSV
│       ├── Relatorios.java         # consultas e relatórios
│       ├── Pessoa.java             # abstrata
│       ├── Cliente.java
│       ├── Profissional.java
│       ├── Agenda.java
│       ├── Agendavel.java          # interface
│       ├── Agendamento.java
│       ├── Retorno.java
│       ├── Procedimento.java       # abstrata
│       ├── Tatuagem.java
│       ├── Piercing.java
│       ├── Retoque.java
│       ├── Sessao.java
│       ├── ItemSessao.java
│       ├── Orcamento.java
│       ├── ItemOrcamento.java
│       ├── ResumoProcedimento.java
│       ├── StatusAgendamento.java
│       ├── StatusOrcamento.java
│       └── *Exception.java         # exceções de domínio
├── dados/                          # arquivos CSV (gerados em execução)
├── bin/                            # classes compiladas (ignorado pelo Git)
└── README.md
```

---

## 🚀 Como executar

### Pré-requisitos
- **JDK 17+** (testado com OpenJDK 21).
- Nenhuma biblioteca externa ou ferramenta de build é necessária.

### Compilar e rodar

```bash
# compilar
javac -d bin src/tracoUrbanoLPOO/*.java

# executar
java -cp bin tracoUrbanoLPOO.Main
```

Também é possível abrir o projeto no **IntelliJ IDEA** ou **Eclipse** (os metadados `.iml` e `.classpath` estão no repositório) e executar a classe `tracoUrbanoLPOO.Main`.

---

## 💾 Persistência

Os dados ficam em arquivos CSV separados por ponto e vírgula (`;`), na pasta `dados/`. Os arquivos e cabeçalhos são criados automaticamente na primeira execução.

| Arquivo | Conteúdo |
|---|---|
| `clientes.csv` | Clientes cadastrados |
| `profissionais.csv` | Profissionais e comissão |
| `tatuagem.csv` | Procedimentos do tipo tatuagem |
| `piercing.csv` | Procedimentos do tipo piercing |
| `retoque.csv` | Procedimentos do tipo retoque |
| `agendamentos.csv` | Agendamentos |
| `sessoes.csv` | Sessões realizadas |
| `itens_sessao.csv` | Itens de cada sessão |
| `orcamentos.csv` | Orçamentos |
| `itens_orcamento.csv` | Itens de cada orçamento |
| `retornos.csv` | Retornos agendados |

Os registros guardam IDs (UUID) para relacionar entidades entre arquivos. Na carga, IDs desconhecidos, linhas malformadas e duplicidades são reportados no terminal e ignorados, sem interromper a inicialização.

> **Dica:** para começar do zero, basta remover os arquivos de `dados/` — o sistema recria a estrutura vazia no próximo início.

---

## 🧠 Conceitos aplicados

- **Herança e classes abstratas**: `Pessoa` → `Cliente`/`Profissional` e `Procedimento` → `Tatuagem`/`Piercing`/`Retoque`.
- **Polimorfismo**: `calcularValor()`, `getTipo()` e `getDiasParaRetorno()` implementados por cada procedimento.
- **Interfaces**: `Agendavel`, permitindo que `Agenda` trate agendamentos e retornos de forma uniforme.
- **Composição**: `Profissional` possui `Agenda`; `Sessao` possui `ItemSessao`; `Orcamento` possui `ItemOrcamento`.
- **Encapsulamento**: validação nos construtores, listas expostas como cópias e transições de estado controladas.
- **Exceções de domínio**: `DadosInvalidosException`, `RegistroNaoEncontradoException`, `OperacaoInvalidaException`, `ConflitoHorarioException`.
- **Enums com comportamento**: `StatusAgendamento` e `StatusOrcamento`.
- **API de datas**: `LocalDate`, `LocalDateTime`, `Duration` e `DateTimeFormatter`.
- **Persistência com `java.nio.file`**: leitura, escrita, anexo e reescrita de CSVs.

---

## 🛠️ Possíveis evoluções

- Suíte de testes automatizados (JUnit) para as regras de negócio.
- Build com Maven ou Gradle.
- Validação de dígito verificador de CPF.
- Edição de cadastros e procedimentos já criados.
- Migração da persistência CSV para banco de dados.

---

<p align="center">Feito com ☕ e <code>java.time</code>.</p>
