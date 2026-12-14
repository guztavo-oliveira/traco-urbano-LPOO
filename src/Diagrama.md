classDiagram
direction TB

    class Pessoa {
        <<abstract>>
        -String id
        -String nome
        -String telefone
        -String email
        +getId() String
        +getNome() String
        +setNome(String nome) void
        +getTelefone() String
        +setTelefone(String telefone) void
        +getEmail() String
        +setEmail(String email) void
        +getPapel() String*
    }

    class Cliente {
        -LocalDate dataNascimento
        +getIdade() int
        +getPapel() String
    }

    class Profissional {
        -String especialidade
        -double percentualComissao
        -Agenda agenda
        +calcularComissao(double valor) double
        +getPapel() String
    }

    Pessoa <|-- Cliente
    Pessoa <|-- Profissional

    class Procedimento {
        <<abstract>>
        -String id
        -String nome
        -double valorBase
        -Duration duracaoEstimada
        +calcularValor() double*
        +getDiasParaRetorno() int*
        +getTipo() String*
    }

    class Tatuagem {
        -double tamanhoCm
        -boolean colorida
        +calcularValor() double
        +getDiasParaRetorno() int
        +getTipo() String
    }

    class Piercing {
        -double valorJoia
        +calcularValor() double
        +getDiasParaRetorno() int
        +getTipo() String
    }

    class Retoque {
        -String descricao
        +calcularValor() double
        +getDiasParaRetorno() int
        +getTipo() String
    }

    Procedimento <|-- Tatuagem
    Procedimento <|-- Piercing
    Procedimento <|-- Retoque

    class Agendavel {
        <<interface>>
        +getInicio() LocalDateTime
        +getDuracao() Duration
        +cancelar() void
    }

    class Agendamento {
        -String id
        -LocalDateTime inicio
        -Duration duracao
        -double valorCombinado
        -StatusAgendamento status
        +getFim() LocalDateTime
        +conflitaCom(Agendavel outroAgendavel) boolean
        +getTempoRestante() Duration
        +concluir() void
        +cancelar() void
        +getInicio() LocalDateTime
        +getDuracao() Duration
    }

    class Retorno {
        -String id
        -LocalDateTime inicio
        -Duration duracao
        -StatusAgendamento status
        +cancelar() void
        +getInicio() LocalDateTime
        +getDuracao() Duration
    }

    Agendavel <|.. Agendamento
    Agendavel <|.. Retorno

    class Sessao {
        -String id
        -LocalDateTime realizadoEm
        -double valorMateriais
        -double descontoPercentual
        -String observacoes
        +getValorFinal() double
        +getComissao() double
        +getRetornoPrevisto() LocalDate
    }

    class ItemSessao {
        -String id
        -int quantidade
        -double valorUnitario
        +getSubtotal() double
    }

    class Orcamento {
        -String id
        -LocalDate criadoEm
        -LocalDate validade
        -double descontoPercentual
        -StatusOrcamento status
        +adicionarItem(ItemOrcamento item) void
        +adicionarItemCarregado(ItemOrcamento item) void
        +getTotal() double
        +aprovar() void
        +recusar() void
        +isVencido() boolean
    }

    class ItemOrcamento {
        -String id
        -int quantidade
        -double valorUnitario
        +getSubtotal() double
    }

    class Agenda {
        -ArrayList~Agendavel~ agendaveis
        +adicionar(Agendavel agendavel) void
        +remover(Agendavel agendavel) void
        +consultarPorData(LocalDate data) ArrayList~Agendavel~
        +verificarDisponibilidade(LocalDateTime inicio, Duration duracao) boolean
        +getAgendaveis() ArrayList~Agendavel~
    }

    class StatusAgendamento {
        <<enumeration>>
        AGENDADO
        CONCLUIDO
        CANCELADO
    }

    class StatusOrcamento {
        <<enumeration>>
        PENDENTE
        APROVADO
        RECUSADO
        VENCIDO
    }

    class Estudio {
    -ArrayList~Cliente~ clientes
    -ArrayList~Profissional~ profissionais
    -ArrayList~Procedimento~ procedimentos
    -ArrayList~Agendamento~ agendamentos
    -ArrayList~Sessao~ sessoes
    -ArrayList~Orcamento~ orcamentos
    -ArrayList~Retorno~ retornos
    +cadastrarCliente(Cliente cliente) void
    +cadastrarProfissional(Profissional profissional) void
    +cadastrarProcedimento(Procedimento procedimento) void
    +buscarCliente(String id) Cliente
    +buscarProfissional(String id) Profissional
    +agendar(Agendamento agendamento) void
    +cancelarAgendamento(String id) void
    +registrarSessao(Sessao sessao) void
    +agendarRetorno(Retorno retorno) void
    +cancelarRetorno(String id) void
    +novoOrcamento(Orcamento orcamento) void
    +aprovarOrcamento(String id) void
    +recusarOrcamento(String id) void
    +salvarDados() void
    +recarregarDados() void
    }

class ValidadorAgendamento {
+validar(Agendavel agendavel, ArrayList~Agendavel~ agendaveis) void
+verificarConflito(Agendavel agendavel, ArrayList~Agendavel~ agendaveis) boolean
}

class Relatorios {
+sessoesDoCliente(String clienteId) List
+sessoesDoProfissional(String profissionalId) List
+agendaDoProfissional(String profissionalId, LocalDate data) List
+proximosAgendamentos() List
+proximoAgendamento() Agendamento
+quantidadeDeSessoesDoProfissional(String profissionalId) int
+faturamentoDoProfissional(String profissionalId) double
+comissaoDoProfissional(String profissionalId) double
+procedimentosMaisRealizados() List
+retornosPendentes() List
+orcamentosPendentes() List
+orcamentosVencidos() List
}

class ResumoProcedimento {
-Procedimento procedimento
-int quantidade
-double valorTotal
+adicionar(int quantidade, double valor) void
}

class EstudioArquivo {
+criarArquivoCsvSeNecessario(Path caminho, String cabecalho) void
+carregarDados(ArrayList clientes, ArrayList profissionais, ArrayList procedimentos, ArrayList agendamentos, ArrayList sessoes, ArrayList orcamentos, ArrayList retornos) void
+salvarDados(ArrayList clientes, ArrayList profissionais, ArrayList procedimentos, ArrayList agendamentos, ArrayList sessoes, ArrayList orcamentos, ArrayList retornos) void
+salvarCliente(Cliente cliente) void
+salvarProfissional(Profissional profissional) void
+salvarProcedimento(Procedimento procedimento) void
+salvarAgendamento(Agendamento agendamento) void
+salvarSessao(Sessao sessao) void
+salvarOrcamento(Orcamento orcamento) void
+salvarRetorno(Retorno retorno) void
+reescreverAgendamentos(ArrayList agendamentos) void
+reescreverOrcamentos(ArrayList orcamentos) void
+reescreverRetornos(ArrayList retornos) void
}

class Menu {
-Scanner scanner
-Estudio estudio
+exibirMenu() void
+executar() void
}

class Main {
+main(String[] args) void
}

class DadosInvalidosException
class ConflitoHorarioException
class RegistroNaoEncontradoException
class OperacaoInvalidaException

%% Todas herdam diretamente de java.lang.Exception

Agenda --> ValidadorAgendamento : utiliza
Relatorios --> Estudio : consulta
Relatorios --> ResumoProcedimento : produz
Menu --> Relatorios : utiliza
Estudio --> EstudioArquivo : utiliza
%% EstudioArquivo lê e grava em dados/: clientes.csv, profissionais.csv,
%% tatuagem.csv, piercing.csv, retoque.csv, agendamentos.csv, sessoes.csv,
%% itens_sessao.csv, orcamentos.csv, itens_orcamento.csv e retornos.csv
Menu --> Estudio : utiliza
Main --> Menu : inicia

%% Associações principais
Agendamento "0..*" --> "1" Cliente : pertence a
Agendamento "0..*" --> "1" Profissional : realizado por

Profissional "1" *-- "1" Agenda : possui

Agendamento "1" --> "0..1" Sessao : gera
Sessao "1" *-- "1..*" ItemSessao : contém
ItemSessao "*" --> "1" Procedimento : utiliza

Orcamento "*" --> "1" Cliente : pertence a
Orcamento "1" *-- "1..*" ItemOrcamento : contém
ItemOrcamento "*" --> "1" Procedimento : refere-se a

Retorno "*" --> "1" Sessao : relacionado a

Agendamento --> StatusAgendamento
Retorno --> StatusAgendamento
Orcamento --> StatusOrcamento