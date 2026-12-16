classDiagram
direction TB

    class Pessoa {
        <<abstract>>
        -String id
        -String nome
        -String cpf
        -String telefone
        -String email
        +cpfValido(String cpf) boolean
        +telefoneValido(String telefone) boolean
        +emailValido(String email) boolean
        +getId() String
        +getNome() String
        +getCpf() String
        +getTelefone() String
        +getEmail() String
        +gerarLinhaArquivo() String
    }

    class Cliente {
        -LocalDate dataNascimento
        +getDataNascimento() LocalDate
        +gerarLinhaArquivo() String
    }

    class Profissional {
        -String especialidade
        -double percentualComissao
        -Agenda agenda
        +getAgenda() Agenda
        +getEspecialidade() String
        +getPercentualComissao() double
        +calcularComissao(double valorServico) double
        +gerarLinhaArquivo() String
    }

    Pessoa <|-- Cliente
    Pessoa <|-- Profissional

    class Procedimento {
        <<abstract>>
        -String id
        -String nome
        -double valorBase
        -Duration duracaoEstimada
        +getId() String
        +getNome() String
        +getValorBase() double
        +getDuracaoEstimada() Duration
        +gerarLinhaArquivo() String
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
        +gerarLinhaArquivo() String
    }

    class Piercing {
        -double valorJoia
        +calcularValor() double
        +getDiasParaRetorno() int
        +getTipo() String
        +gerarLinhaArquivo() String
    }

    class Retoque {
        -String descricao
        +calcularValor() double
        +getDiasParaRetorno() int
        +getTipo() String
        +gerarLinhaArquivo() String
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
        -Cliente cliente
        -Profissional profissional
        +getId() String
        +getCliente() Cliente
        +getProfissional() Profissional
        +getInicio() LocalDateTime
        +getDuracao() Duration
        +getValorCombinado() double
        +getStatus() StatusAgendamento
        +concluir() void
        +cancelar() void
        +cancelarAgendamento() void
        +gerarLinhaArquivo() String
    }

    class Retorno {
        -String id
        -LocalDateTime inicio
        -Duration duracao
        -StatusAgendamento status
        -Sessao sessao
        +getId() String
        +getSessao() Sessao
        +getInicio() LocalDateTime
        +getDuracao() Duration
        +getStatus() StatusAgendamento
        +cancelar() void
        +gerarLinhaArquivo() String
    }

    Agendavel <|.. Agendamento
    Agendavel <|.. Retorno

    class Agenda {
        -ArrayList~Agendavel~ agendaveis
        +adicionar(Agendavel agendavel) void
        +remover(Agendavel agendavel) void
        +verificarDisponibilidade(LocalDateTime inicio, Duration duracao) boolean
    }

    class Sessao {
        -String id
        -Agendamento agendamento
        -LocalDateTime realizadoEm
        -double valorMateriais
        -double descontoPercentual
        -String observacoes
        -ArrayList~ItemSessao~ itens
        +getId() String
        +getAgendamento() Agendamento
        +getRealizadoEm() LocalDateTime
        +adicionarItem(ItemSessao item) void
        +getItens() ArrayList~ItemSessao~
        +getValorProcedimentos() double
        +getValorFinal() double
        +getComissao() double
        +getRetornoPrevisto() LocalDate
        +gerarLinhaArquivo() String
    }

    class ItemSessao {
        -String id
        -Procedimento procedimento
        -int quantidade
        -double valorUnitario
        +getId() String
        +getProcedimento() Procedimento
        +getQuantidade() int
        +getSubtotal() double
        +gerarLinhaArquivo(String sessaoId) String
    }

    class Orcamento {
        -String id
        -Cliente cliente
        -LocalDate criadoEm
        -LocalDate validade
        -double descontoPercentual
        -StatusOrcamento status
        -ArrayList~ItemOrcamento~ itens
        +getId() String
        +getCliente() Cliente
        +getCriadoEm() LocalDate
        +getValidade() LocalDate
        +getDescontoPercentual() double
        +getStatus() StatusOrcamento
        +adicionarItem(ItemOrcamento item) void
        +adicionarItemCarregado(ItemOrcamento item) void
        +getItens() ArrayList~ItemOrcamento~
        +getTotal() double
        +aprovar() void
        +recusar() void
        +verificarVencimento() void
        +gerarLinhaArquivo() String
    }

    class ItemOrcamento {
        -String id
        -Procedimento procedimento
        -int quantidade
        -double valorUnitario
        +getId() String
        +getProcedimento() Procedimento
        +getQuantidade() int
        +getValorUnitario() double
        +getSubtotal() double
        +gerarLinhaArquivo(String orcamentoId) String
    }

    class ResumoProcedimento {
        -Procedimento procedimento
        -int quantidade
        -double valorTotal
        +adicionar(int quantidade, double valor) void
        +getProcedimento() Procedimento
        +getQuantidade() int
        +getValorTotal() double
        +compareTo(ResumoProcedimento outro) int
    }

    ResumoProcedimento ..|> Comparable

    class StatusAgendamento {
        <<enumeration>>
        AGENDADO
        CONCLUIDO
        CANCELADO
        -String descricao
        +getDescricao() String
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
        -EstudioArquivo arquivoDados
        +cadastrarCliente(Cliente cliente) void
        +cadastrarProfissional(Profissional profissional) void
        +cadastrarProcedimento(Procedimento procedimento) void
        +buscarAgendamento(String id) Agendamento
        +buscarSessao(String id) Sessao
        +buscarOrcamento(String id) Orcamento
        +buscarRetorno(String id) Retorno
        +agendar(Agendamento agendamento) void
        +cancelarAgendamento(String id) void
        +registrarSessao(Sessao sessao) void
        +agendarRetorno(Retorno retorno) void
        +cancelarRetorno(String id) void
        +novoOrcamento(Orcamento orcamento) void
        +aprovarOrcamento(String id) void
        +recusarOrcamento(String id) void
        +getClientes() ArrayList~Cliente~
        +getProfissionais() ArrayList~Profissional~
        +getProcedimentos() ArrayList~Procedimento~
        +getAgendamentos() ArrayList~Agendamento~
        +getSessoes() ArrayList~Sessao~
        +getOrcamentos() ArrayList~Orcamento~
        +getRetornos() ArrayList~Retorno~
        +salvarDados() void
        +recarregarDados() void
    }

    class EstudioArquivo {
        +carregarDados(ArrayList clientes, ArrayList profissionais, ArrayList procedimentos, ArrayList agendamentos, ArrayList sessoes, ArrayList orcamentos, ArrayList retornos) void
        +salvarDados(ArrayList clientes, ArrayList profissionais, ArrayList procedimentos, ArrayList agendamentos, ArrayList sessoes, ArrayList orcamentos, ArrayList retornos) void
        +salvarCliente(Cliente cliente) void
        +salvarProfissional(Profissional profissional) void
        +salvarProcedimento(Procedimento procedimento) void
        +salvarAgendamento(Agendamento agendamento) void
        +salvarSessao(Sessao sessao) void
        +salvarOrcamento(Orcamento orcamento) void
        +salvarRetorno(Retorno retorno) void
        +reescreverAgendamentos(ArrayList~Agendamento~ agendamentos) void
        +reescreverOrcamentos(ArrayList~Orcamento~ orcamentos) void
        +reescreverRetornos(ArrayList~Retorno~ retornos) void
    }

    class Relatorios {
        -Estudio estudio
        +sessoesDoCliente(String clienteId) ArrayList~Sessao~
        +sessoesDoProfissional(String profissionalId) ArrayList~Sessao~
        +agendaDoProfissional(String profissionalId, LocalDate data) ArrayList~Agendavel~
        +proximosAgendamentos() ArrayList~Agendamento~
        +proximoAgendamento() Agendamento
        +quantidadeDeSessoesDoProfissional(String profissionalId) int
        +faturamentoDoProfissional(String profissionalId) double
        +comissaoDoProfissional(String profissionalId) double
        +procedimentosMaisRealizados() ArrayList~ResumoProcedimento~
        +retornosPendentes() ArrayList~Retorno~
        +orcamentosPendentes() ArrayList~Orcamento~
        +orcamentosVencidos() ArrayList~Orcamento~
    }

    class Menu {
        -Scanner scanner
        -LeitorTerminal leitor
        -Estudio estudio
        -Relatorios relatorios
        -DateTimeFormatter formatoData
        -DateTimeFormatter formatoDataHora
        +executar() void
    }

    class LeitorTerminal {
        -Scanner scanner
        -DateTimeFormatter formatoData
        -DateTimeFormatter formatoDataHora
        +lerInteiro(String mensagem) Integer
        +lerDoubleComZeroPadrao(String mensagem) Double
        +lerSimNao(String mensagem) Boolean
        +lerTextoOpcional(String mensagem) String
        +lerCpf(String mensagem) String
        +lerEmail(String mensagem) String
        +lerTelefone(String mensagem) String
        +lerData(String mensagem) LocalDate
        +lerDataHora(String mensagem) LocalDateTime
        +lerTexto(String mensagem) String
    }

    class Main {
        +main(String[] args) void
    }

    class DadosInvalidosException
    class ConflitoHorarioException
    class RegistroNaoEncontradoException
    class OperacaoInvalidaException

    %% Todas herdam diretamente de java.lang.Exception

    Main --> Menu : inicia
    Menu --> Estudio : utiliza
    Menu --> Relatorios : utiliza
    Menu --> LeitorTerminal : utiliza
    Relatorios --> Estudio : consulta
    Relatorios --> ResumoProcedimento : produz
    Estudio --> EstudioArquivo : utiliza
    %% EstudioArquivo lê e grava em dados/: clientes.csv, profissionais.csv,
    %% tatuagem.csv, piercing.csv, retoque.csv, agendamentos.csv, sessoes.csv,
    %% itens_sessao.csv, orcamentos.csv, itens_orcamento.csv e retornos.csv

    %% Associações principais
    Profissional "1" *-- "1" Agenda : possui
    Agenda "1" o-- "0..*" Agendavel : agendamentos

    Agendamento "0..*" --> "1" Cliente : pertence a
    Agendamento "0..*" --> "1" Profissional : realizado por

    Sessao "0..1" --> "1" Agendamento : pertence a
    Sessao "1" *-- "0..*" ItemSessao : contém
    ItemSessao "*" --> "1" Procedimento : utiliza

    Orcamento "*" --> "1" Cliente : pertence a
    Orcamento "1" *-- "0..*" ItemOrcamento : contém
    ItemOrcamento "*" --> "1" Procedimento : refere-se a

    Retorno "*" --> "1" Sessao : relacionado a

    ResumoProcedimento "*" --> "1" Procedimento : agrega

    Estudio "1" o-- "0..*" Cliente
    Estudio "1" o-- "0..*" Profissional
    Estudio "1" o-- "0..*" Procedimento
    Estudio "1" o-- "0..*" Agendamento
    Estudio "1" o-- "0..*" Sessao
    Estudio "1" o-- "0..*" Orcamento
    Estudio "1" o-- "0..*" Retorno

    Agendamento --> StatusAgendamento
    Retorno --> StatusAgendamento
    Orcamento --> StatusOrcamento
