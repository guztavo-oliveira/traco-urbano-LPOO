package tracoUrbanoLPOO;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    private Scanner scanner;
    private LeitorTerminal leitor;
    private Estudio estudio;
    private Relatorios relatorios;
    private DateTimeFormatter formatoData;
    private DateTimeFormatter formatoDataHora;

    public Menu() {
        this.scanner = new Scanner(System.in);
        this.leitor = new LeitorTerminal(this.scanner);
        this.estudio = new Estudio();
        this.relatorios = new Relatorios(this.estudio);
        this.formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        this.formatoDataHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    }

    private int lerOpcao() {
        Integer opcao = leitor.lerInteiro("Escolha uma opção: ");

        if (opcao == null) {
            return 0;
        }

        return opcao;
    }

    public void executar() {
        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    menuCadastros();
                    break;

                case 2:
                    menuAgendamentos();
                    break;

                case 3:
                    menuSessoes();
                    break;

                case 4:
                    menuOrcamentos();
                    break;

                case 5:
                    menuRetornos();
                    break;

                case 6:
                    menuListagens();
                    break;

                case 7:
                    menuRelatorios();
                    break;

                case 8:
                    menuDados();
                    break;

                case 0:
                    System.out.println("Sistema encerrado. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n========================================");
        System.out.println("              TRAÇO URBANO");
        System.out.println("       Sistema de Gestão do Estúdio");
        System.out.println("========================================");
        System.out.println("1. Cadastros");
        System.out.println("2. Agendamentos");
        System.out.println("3. Sessões");
        System.out.println("4. Orçamentos");
        System.out.println("5. Retornos");
        System.out.println("6. Listagens");
        System.out.println("7. Relatórios");
        System.out.println("8. Dados do Sistema");
        System.out.println("0. Sair");
        System.out.println("========================================");
    }

    private void menuCadastros() {
        int opcao;

        do {
            System.out.println("\n===== CADASTROS =====");
            System.out.println("1. Cadastrar cliente");
            System.out.println("2. Cadastrar profissional");
            System.out.println("3. Cadastrar procedimento");
            System.out.println("0. Voltar");

            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    cadastrarCliente();
                    break;

                case 2:
                    cadastrarProfissional();
                    break;

                case 3:
                    cadastrarProcedimento();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void menuListagens() {
        int opcao;

        do {
            System.out.println("\n===== LISTAGENS =====");
            System.out.println("1. Listar clientes");
            System.out.println("2. Listar profissionais");
            System.out.println("3. Listar procedimentos");
            System.out.println("0. Voltar");

            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    listarClientes();
                    break;

                case 2:
                    listarProfissionais();
                    break;

                case 3:
                    listarProcedimentos();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void cadastrarCliente() {
        System.out.println("\n--- Novo cliente ---");
        System.out.println("(Digite 0 a qualquer momento para cancelar)");

        String nome = leitor.lerTexto("Nome: ");
        if (nome == null) {
            mensagemCancelada();
            return;
        }

        String cpf = leitor.lerCpf(
                "CPF (somente números, sem pontos ou traços): ");
        if (cpf == null) {
            mensagemCancelada();
            return;
        }

        String email = leitor.lerEmail("E-mail: ");
        if (email == null) {
            mensagemCancelada();
            return;
        }

        String telefone = leitor.lerTelefone(
                "Telefone com DDD (51999999999): ");
        if (telefone == null) {
            mensagemCancelada();
            return;
        }

        LocalDate dataNascimento = leitor.lerData(
                "Data de nascimento (dd/MM/yyyy): ");
        if (dataNascimento == null) {
            mensagemCancelada();
            return;
        }

        try {
            Cliente cliente = new Cliente(nome, cpf, email, telefone,
                    dataNascimento);
            estudio.cadastrarCliente(cliente);

            System.out.println("Cliente cadastrado com sucesso!");
        } catch (DadosInvalidosException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dados inválidos: " + e.getMessage());
        }
    }

    private void cadastrarProfissional() {
        System.out.println("\n--- Novo profissional ---");
        System.out.println("(Digite 0 a qualquer momento para cancelar)");

        String nome = leitor.lerTexto("Nome: ");
        if (nome == null) {
            mensagemCancelada();
            return;
        }

        String cpf = leitor.lerCpf(
                "CPF (somente números, sem pontos ou traços): ");
        if (cpf == null) {
            mensagemCancelada();
            return;
        }

        String telefone = leitor.lerTelefone(
                "Telefone com DDD (51999999999): ");
        if (telefone == null) {
            mensagemCancelada();
            return;
        }

        String email = leitor.lerEmail("E-mail: ");
        if (email == null) {
            mensagemCancelada();
            return;
        }

        String especialidade = leitor.lerTexto("Especialidade: ");
        if (especialidade == null) {
            mensagemCancelada();
            return;
        }

        Double percentualComissao = leitor.lerDoubleComZeroPadrao(
                "Percentual de comissão (0 a 100; Enter para 0): ");
        if (percentualComissao == null) {
            mensagemCancelada();
            return;
        }

        if (percentualComissao < 0 || percentualComissao > 100) {
            System.out.println("O percentual deve estar entre 0 e 100.");
            return;
        }

        try {
            Profissional profissional = new Profissional(nome, cpf, telefone,
                    email, especialidade, percentualComissao);
            estudio.cadastrarProfissional(profissional);

            System.out.println("Profissional cadastrado com sucesso!");
        } catch (DadosInvalidosException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dados inválidos: " + e.getMessage());
        }
    }

    private void cadastrarProcedimento() {
        System.out.println("\n--- Novo procedimento ---");
        System.out.println("1. Tatuagem");
        System.out.println("2. Piercing");
        System.out.println("3. Retoque");
        System.out.println("0. Cancelar");

        int tipo = lerOpcao();

        if (tipo == 0) {
            mensagemCancelada();
            return;
        }

        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo de procedimento inválido.");
            return;
        }

        String nome = leitor.lerTexto("Nome: ");
        if (nome == null) {
            mensagemCancelada();
            return;
        }

        Double valorBase = leitor.lerDoubleComZeroPadrao(
                "Valor base (R$; Enter para 0): ");
        if (valorBase == null) {
            mensagemCancelada();
            return;
        }

        if (valorBase < 0) {
            System.out.println("O valor base não pode ser negativo.");
            return;
        }

        Integer minutos = leitor.lerInteiro("Duração estimada (minutos): ");
        if (minutos == null) {
            mensagemCancelada();
            return;
        }

        if (minutos <= 0) {
            System.out.println("A duração deve ser maior que zero.");
            return;
        }

        Duration duracao = Duration.ofMinutes(minutos);
        Procedimento procedimento = null;

        try {
            if (tipo == 1) {
                Double tamanhoCm = leitor.lerDoubleComZeroPadrao(
                        "Tamanho (cm; Enter para 0): ");
                if (tamanhoCm == null) {
                    mensagemCancelada();
                    return;
                }

                if (tamanhoCm < 0) {
                    System.out.println("O tamanho não pode ser negativo.");
                    return;
                }

                Boolean colorida = leitor.lerSimNao(
                        "Tatuagem colorida? (s/n): ");
                if (colorida == null) {
                    mensagemCancelada();
                    return;
                }

                procedimento = new Tatuagem(nome, valorBase, duracao,
                        tamanhoCm, colorida);
            } else if (tipo == 2) {
                Double valorJoia = leitor.lerDoubleComZeroPadrao(
                        "Valor da joia (R$; Enter para 0): ");
                if (valorJoia == null) {
                    mensagemCancelada();
                    return;
                }

                if (valorJoia < 0) {
                    System.out.println("O valor da joia não pode ser negativo.");
                    return;
                }

                procedimento = new Piercing(nome, valorBase, duracao,
                        valorJoia);
            } else {
                String descricao = leitor.lerTexto("Descrição do retoque: ");
                if (descricao == null) {
                    mensagemCancelada();
                    return;
                }

                procedimento = new Retoque(nome, valorBase, duracao,
                        descricao);
            }

            estudio.cadastrarProcedimento(procedimento);

            System.out.println("Procedimento cadastrado com sucesso!");
        } catch (DadosInvalidosException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dados inválidos: " + e.getMessage());
        }
    }

    private void listarClientes() {
        ArrayList<Cliente> clientes = estudio.getClientes();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.println("\n--- Clientes cadastrados ---");

        for (int i = 0; i < clientes.size(); i++) {
            Cliente cliente = clientes.get(i);

            System.out.println((i + 1) + ". " + cliente.getNome()
                    + " | CPF: " + cliente.getCpf()
                    + " | Telefone: " + cliente.getTelefone()
                    + " | E-mail: " + cliente.getEmail()
                    + " | Nascimento: "
                    + cliente.getDataNascimento().format(formatoData));
        }
    }

    private void listarProfissionais() {
        ArrayList<Profissional> profissionais = estudio.getProfissionais();

        if (profissionais.isEmpty()) {
            System.out.println("Nenhum profissional cadastrado.");
            return;
        }

        System.out.println("\n--- Profissionais cadastrados ---");

        for (int i = 0; i < profissionais.size(); i++) {
            Profissional profissional = profissionais.get(i);

            System.out.println((i + 1) + ". " + profissional.getNome()
                    + " | Especialidade: " + profissional.getEspecialidade()
                    + " | Comissão: " + profissional.getPercentualComissao()
                    + "%");
        }
    }

    private void listarProcedimentos() {
        ArrayList<Procedimento> procedimentos = estudio.getProcedimentos();

        if (procedimentos.isEmpty()) {
            System.out.println("Nenhum procedimento cadastrado.");
            return;
        }

        System.out.println("\n--- Procedimentos cadastrados ---");

        for (int i = 0; i < procedimentos.size(); i++) {
            Procedimento procedimento = procedimentos.get(i);

            System.out.println((i + 1) + ". " + procedimento.getNome()
                    + " | Tipo: " + procedimento.getTipo()
                    + " | Valor: R$ "
                    + String.format("%.2f", procedimento.calcularValor())
                    + " | Duração: "
                    + procedimento.getDuracaoEstimada().toMinutes() + " min");
        }
    }

    private void menuAgendamentos() {
        int opcao;

        do {
            System.out.println("\n===== AGENDAMENTOS =====");
            System.out.println("1. Realizar agendamento");
            System.out.println("2. Cancelar agendamento");
            System.out.println("3. Listar agendamentos");
            System.out.println("4. Consultar disponibilidade");
            System.out.println("5. Consultar próximos agendamentos");
            System.out.println("0. Voltar");

            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    realizarAgendamento();
                    break;

                case 2:
                    cancelarAgendamento();
                    break;

                case 3:
                    listarAgendamentos();
                    break;

                case 4:
                    consultarDisponibilidade();
                    break;

                case 5:
                    listarProximosAgendamentos();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void realizarAgendamento() {
        System.out.println("\n--- Realizar agendamento ---");

        Cliente cliente = selecionarCliente();
        if (cliente == null) {
            return;
        }

        Profissional profissional = selecionarProfissional();
        if (profissional == null) {
            return;
        }

        LocalDateTime inicio = leitor.lerDataHora(
                "Data e hora (dd/MM/yyyy HH:mm): ");
        if (inicio == null) {
            mensagemCancelada();
            return;
        }

        Integer minutos = leitor.lerInteiro("Duração (minutos): ");
        if (minutos == null) {
            mensagemCancelada();
            return;
        }

        if (minutos <= 0) {
            System.out.println("A duração deve ser maior que zero.");
            return;
        }

        Double valorCombinado = leitor.lerDoubleComZeroPadrao(
                "Valor combinado (R$; Enter para 0): ");
        if (valorCombinado == null) {
            mensagemCancelada();
            return;
        }

        if (valorCombinado < 0) {
            System.out.println("O valor não pode ser negativo.");
            return;
        }

        try {
            Agendamento agendamento = new Agendamento(cliente, profissional,
                    inicio, Duration.ofMinutes(minutos), valorCombinado,
                    StatusAgendamento.AGENDADO);
            estudio.agendar(agendamento);

            System.out.println("Agendamento realizado com sucesso!");
        } catch (DadosInvalidosException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (ConflitoHorarioException e) {
            System.out.println("Conflito de horário: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dados inválidos: " + e.getMessage());
        }
    }

    private void cancelarAgendamento() {
        System.out.println("\n--- Cancelar agendamento ---");

        Agendamento agendamento = selecionarAgendamento();
        if (agendamento == null) {
            return;
        }

        try {
            estudio.cancelarAgendamento(agendamento.getId());

            System.out.println("Agendamento cancelado com sucesso!");
        } catch (RegistroNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (OperacaoInvalidaException e) {
            System.out.println("Operação inválida: " + e.getMessage());
        }
    }

    private void listarAgendamentos() {
        ArrayList<Agendamento> agendamentos = estudio.getAgendamentos();

        if (agendamentos.isEmpty()) {
            System.out.println("Nenhum agendamento cadastrado.");
            return;
        }

        System.out.println("\n--- Agendamentos ---");

        for (int i = 0; i < agendamentos.size(); i++) {
            Agendamento agendamento = agendamentos.get(i);

            System.out.println((i + 1) + ". "
                    + agendamento.getInicio().format(formatoDataHora)
                    + " | Cliente: " + agendamento.getCliente().getNome()
                    + " | Profissional: "
                    + agendamento.getProfissional().getNome()
                    + " | Status: "
                    + agendamento.getStatus().getDescricao()
                    + " | Valor: R$ "
                    + String.format("%.2f",
                            agendamento.getValorCombinado()));
        }
    }

    private void consultarDisponibilidade() {
        System.out.println("\n--- Consultar disponibilidade ---");

        Profissional profissional = selecionarProfissional();
        if (profissional == null) {
            return;
        }

        LocalDateTime inicio = leitor.lerDataHora(
                "Data e hora (dd/MM/yyyy HH:mm): ");
        if (inicio == null) {
            mensagemCancelada();
            return;
        }

        if (inicio.isBefore(LocalDateTime.now())) {
            System.out.println("A data e hora informadas estão no passado.");
            return;
        }

        Integer minutos = leitor.lerInteiro("Duração (minutos): ");
        if (minutos == null) {
            mensagemCancelada();
            return;
        }

        if (minutos <= 0) {
            System.out.println("A duração deve ser maior que zero.");
            return;
        }

        boolean disponivel = profissional.getAgenda().verificarDisponibilidade(
                inicio, Duration.ofMinutes(minutos));

        if (disponivel) {
            System.out.println("Horário disponível.");
        } else {
            System.out.println("Horário indisponível: já existe um atendimento "
                    + "nesse período para este profissional.");
        }
    }

    private void listarProximosAgendamentos() {
        ArrayList<Agendamento> proximos = relatorios.proximosAgendamentos();

        if (proximos.isEmpty()) {
            System.out.println("Nenhum agendamento futuro.");
            return;
        }

        System.out.println("\n--- Próximos agendamentos ---");

        for (int i = 0; i < proximos.size(); i++) {
            Agendamento agendamento = proximos.get(i);

            System.out.println((i + 1) + ". "
                    + agendamento.getInicio().format(formatoDataHora)
                    + " | Cliente: " + agendamento.getCliente().getNome()
                    + " | Profissional: "
                    + agendamento.getProfissional().getNome());
        }
    }

    private void menuSessoes() {
        int opcao;

        do {
            System.out.println("\n===== SESSÕES =====");
            System.out.println("1. Registrar sessão realizada");
            System.out.println("2. Histórico de sessões por cliente");
            System.out.println("3. Consultar sessões por profissional");
            System.out.println("0. Voltar");

            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    registrarSessao();
                    break;

                case 2:
                    relatorioHistoricoCliente();
                    break;

                case 3:
                    relatorioSessoesProfissional();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void registrarSessao() {
        System.out.println("\n--- Registrar sessão ---");

        Agendamento agendamento = selecionarAgendamento();
        if (agendamento == null) {
            return;
        }

        if (agendamento.getStatus() != StatusAgendamento.AGENDADO) {
            System.out.println("Selecione um agendamento com status agendado.");
            return;
        }

        Double valorMateriais = leitor.lerDoubleComZeroPadrao(
                "Valor de materiais (R$; Enter para 0): ");
        if (valorMateriais == null) {
            mensagemCancelada();
            return;
        }

        if (valorMateriais < 0) {
            System.out.println("O valor de materiais não pode ser negativo.");
            return;
        }

        Double descontoPercentual = leitor.lerDoubleComZeroPadrao(
                "Desconto (%); Enter para 0: ");
        if (descontoPercentual == null) {
            mensagemCancelada();
            return;
        }

        if (descontoPercentual < 0 || descontoPercentual > 100) {
            System.out.println("O desconto deve estar entre 0 e 100.");
            return;
        }

        String observacoes;

        while (true) {
            observacoes = leitor.lerTextoOpcional(
                    "Observações: ");

            if (observacoes == null) {
                mensagemCancelada();
                return;
            }

            if (observacoes.contains(";")) {
                System.out.println(
                        "As observações não podem conter ponto e vírgula.");
                continue;
            }

            break;
        }

        Sessao sessao = new Sessao(agendamento, LocalDateTime.now(),
                valorMateriais, descontoPercentual, observacoes);

        boolean adicionarItens = true;

        while (adicionarItens) {
            Procedimento procedimento = selecionarProcedimento();

            if (procedimento == null) {
                if (sessao.getItens().isEmpty()) {
                    System.out.println(
                            "A sessão precisa de pelo menos um item.");
                    return;
                }

                break;
            }

            Integer quantidade = leitor.lerInteiro("Quantidade: ");

            if (quantidade == null) {
                if (sessao.getItens().isEmpty()) {
                    System.out.println(
                            "A sessão precisa de pelo menos um item.");
                    return;
                }

                break;
            }

            if (quantidade <= 0) {
                System.out.println("A quantidade deve ser maior que zero.");
                continue;
            }

            double valorUnitario = procedimento.calcularValor();
            ItemSessao item = new ItemSessao(procedimento, quantidade,
                    valorUnitario);
            sessao.adicionarItem(item);

            System.out.println("Item adicionado: " + procedimento.getNome()
                    + " | Quantidade: " + quantidade
                    + " | Subtotal: R$ "
                    + String.format("%.2f", item.getSubtotal()));

            Boolean continuar = leitor.lerSimNao(
                    "Adicionar outro item? (s/n): ");

            if (continuar == null || !continuar) {
                adicionarItens = false;
            }
        }

        try {
            estudio.registrarSessao(sessao);

            System.out.println("Sessão registrada com sucesso!");
            System.out.println("Valor final: R$ "
                    + String.format("%.2f", sessao.getValorFinal()));
            System.out.println("Comissão: R$ "
                    + String.format("%.2f", sessao.getComissao()));

            Boolean desejaRetorno = leitor.lerSimNao(
                    "Deseja agendar o retorno? (s/n): ");

            if (desejaRetorno != null && desejaRetorno) {
                agendarRetornoParaSessao(sessao);
            }
        } catch (RegistroNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (OperacaoInvalidaException e) {
            System.out.println("Operação inválida: " + e.getMessage());
        } catch (DadosInvalidosException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dados inválidos: " + e.getMessage());
        }
    }

    private void agendarRetornoParaSessao(Sessao sessao) {
        LocalDate previsto = sessao.getRetornoPrevisto();

        if (previsto != null) {
            System.out.println("Retorno previsto para: "
                    + previsto.format(formatoData));
        }

        LocalDateTime inicio = leitor.lerDataHora(
                "Data e hora do retorno (dd/MM/yyyy HH:mm): ");
        if (inicio == null) {
            mensagemCancelada();
            return;
        }

        Integer minutos = leitor.lerInteiro(
                "Duração do retorno (minutos): ");
        if (minutos == null) {
            mensagemCancelada();
            return;
        }

        if (minutos <= 0) {
            System.out.println("A duração deve ser maior que zero.");
            return;
        }

        try {
            Retorno retorno = new Retorno(sessao, inicio,
                    Duration.ofMinutes(minutos));
            estudio.agendarRetorno(retorno);

            System.out.println("Retorno agendado com sucesso!");
        } catch (RegistroNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (ConflitoHorarioException e) {
            System.out.println("Conflito de horário: " + e.getMessage());
        } catch (DadosInvalidosException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dados inválidos: " + e.getMessage());
        }
    }

    private void menuOrcamentos() {
        int opcao;

        do {
            System.out.println("\n===== ORÇAMENTOS =====");
            System.out.println("1. Criar orçamento");
            System.out.println("2. Consultar orçamentos");
            System.out.println("3. Aprovar orçamento");
            System.out.println("4. Recusar orçamento");
            System.out.println("5. Consultar orçamentos pendentes");
            System.out.println("0. Voltar");

            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    criarOrcamento();
                    break;

                case 2:
                    consultarOrcamento();
                    break;

                case 3:
                    aprovarOrcamento();
                    break;

                case 4:
                    recusarOrcamento();
                    break;

                case 5:
                    listarOrcamentosPendentes();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void criarOrcamento() {
        System.out.println("\n--- Novo orçamento ---");

        Cliente cliente = selecionarCliente();
        if (cliente == null) {
            return;
        }

        LocalDate hoje = LocalDate.now();
        LocalDate validade = leitor.lerData(
                "Validade do orçamento (dd/MM/yyyy): ");
        if (validade == null) {
            mensagemCancelada();
            return;
        }

        Double descontoPercentual = leitor.lerDoubleComZeroPadrao(
                "Desconto (%); Enter para 0: ");
        if (descontoPercentual == null) {
            mensagemCancelada();
            return;
        }

        if (descontoPercentual < 0 || descontoPercentual > 100) {
            System.out.println("O desconto deve estar entre 0 e 100.");
            return;
        }

        Orcamento orcamento;

        try {
            orcamento = new Orcamento(cliente, hoje, validade,
                    descontoPercentual);
        } catch (IllegalArgumentException e) {
            System.out.println("Dados inválidos: " + e.getMessage());
            return;
        }

        boolean adicionarItens = true;

        while (adicionarItens) {
            Procedimento procedimento = selecionarProcedimento();

            if (procedimento == null) {
                if (orcamento.getItens().isEmpty()) {
                    System.out.println(
                            "O orçamento precisa de pelo menos um item.");
                    return;
                }

                break;
            }

            Integer quantidade = leitor.lerInteiro("Quantidade: ");

            if (quantidade == null) {
                if (orcamento.getItens().isEmpty()) {
                    System.out.println(
                            "O orçamento precisa de pelo menos um item.");
                    return;
                }

                break;
            }

            if (quantidade <= 0) {
                System.out.println("A quantidade deve ser maior que zero.");
                continue;
            }

            double valorUnitario = procedimento.calcularValor();
            ItemOrcamento item = new ItemOrcamento(procedimento, quantidade,
                    valorUnitario);
            orcamento.adicionarItem(item);

            System.out.println("Item adicionado: " + procedimento.getNome()
                    + " | Quantidade: " + quantidade
                    + " | Subtotal: R$ "
                    + String.format("%.2f", item.getSubtotal()));

            Boolean continuar = leitor.lerSimNao(
                    "Adicionar outro item? (s/n): ");

            if (continuar == null || !continuar) {
                adicionarItens = false;
            }
        }

        try {
            estudio.novoOrcamento(orcamento);

            System.out.println("Orçamento criado com sucesso!");
            exibirOrcamento(orcamento);
        } catch (DadosInvalidosException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void consultarOrcamento() {
        System.out.println("\n--- Consultar orçamento ---");

        Orcamento orcamento = selecionarOrcamento();
        if (orcamento == null) {
            return;
        }

        exibirOrcamento(orcamento);
    }

    private void exibirOrcamento(Orcamento orcamento) {
        System.out.println("\n--- Detalhes do orçamento ---");
        System.out.println("Cliente: " + orcamento.getCliente().getNome());
        System.out.println("Criado em: "
                + orcamento.getCriadoEm().format(formatoData));
        System.out.println("Validade: "
                + orcamento.getValidade().format(formatoData));
        System.out.println("Status: " + orcamento.getStatus());
        System.out.println("Desconto: " + orcamento.getDescontoPercentual()
                + "%");
        System.out.println("Itens:");

        for (ItemOrcamento item : orcamento.getItens()) {
            System.out.println("- " + item.getProcedimento().getNome()
                    + " | Quantidade: " + item.getQuantidade()
                    + " | Unitário: R$ "
                    + String.format("%.2f", item.getValorUnitario())
                    + " | Subtotal: R$ "
                    + String.format("%.2f", item.getSubtotal()));
        }

        System.out.println("Total: R$ "
                + String.format("%.2f", orcamento.getTotal()));
    }

    private void aprovarOrcamento() {
        System.out.println("\n--- Aprovar orçamento ---");

        Orcamento orcamento = selecionarOrcamento();
        if (orcamento == null) {
            return;
        }

        try {
            estudio.aprovarOrcamento(orcamento.getId());

            System.out.println("Orçamento aprovado com sucesso!");
        } catch (RegistroNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (OperacaoInvalidaException e) {
            System.out.println("Operação inválida: " + e.getMessage());
        }
    }

    private void recusarOrcamento() {
        System.out.println("\n--- Recusar orçamento ---");

        Orcamento orcamento = selecionarOrcamento();
        if (orcamento == null) {
            return;
        }

        try {
            estudio.recusarOrcamento(orcamento.getId());

            System.out.println("Orçamento recusado com sucesso!");
        } catch (RegistroNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (OperacaoInvalidaException e) {
            System.out.println("Operação inválida: " + e.getMessage());
        }
    }

    private void listarOrcamentosPendentes() {
        exibirOrcamentos("Orçamentos pendentes",
                "Nenhum orçamento pendente.",
                relatorios.orcamentosPendentes());
    }

    private void exibirOrcamentos(String titulo, String mensagemVazia,
            ArrayList<Orcamento> orcamentos) {
        System.out.println("\n--- " + titulo + " ---");

        if (orcamentos.isEmpty()) {
            System.out.println(mensagemVazia);
            return;
        }

        for (int i = 0; i < orcamentos.size(); i++) {
            Orcamento orcamento = orcamentos.get(i);

            System.out.println((i + 1) + ". "
                    + orcamento.getCliente().getNome()
                    + " | Criado em: "
                    + orcamento.getCriadoEm().format(formatoData)
                    + " | Validade: "
                    + orcamento.getValidade().format(formatoData)
                    + " | Total: R$ "
                    + formatarValor(orcamento.getTotal()));
        }
    }

    private void menuRetornos() {
        int opcao;

        do {
            System.out.println("\n===== RETORNOS =====");
            System.out.println("1. Agendar retorno");
            System.out.println("2. Consultar retornos pendentes");
            System.out.println("3. Cancelar retorno");
            System.out.println("0. Voltar");

            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    agendarRetorno();
                    break;

                case 2:
                    listarRetornosPendentes();
                    break;

                case 3:
                    cancelarRetorno();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void agendarRetorno() {
        System.out.println("\n--- Agendar retorno ---");

        Sessao sessao = selecionarSessao();
        if (sessao == null) {
            return;
        }

        agendarRetornoParaSessao(sessao);
    }

    private void listarRetornosPendentes() {
        ArrayList<Retorno> retornos = relatorios.retornosPendentes();

        System.out.println("\n--- Retornos pendentes ---");

        if (retornos.isEmpty()) {
            System.out.println("Nenhum retorno pendente.");
            return;
        }

        for (int i = 0; i < retornos.size(); i++) {
            Retorno retorno = retornos.get(i);

            System.out.println((i + 1) + ". "
                    + retorno.getInicio().format(formatoDataHora)
                    + " | Cliente: "
                    + retorno.getSessao().getAgendamento().getCliente()
                            .getNome()
                    + " | Profissional: "
                    + retorno.getSessao().getAgendamento()
                            .getProfissional().getNome());
        }
    }

    private void cancelarRetorno() {
        System.out.println("\n--- Cancelar retorno ---");

        Retorno retorno = selecionarRetorno();
        if (retorno == null) {
            return;
        }

        try {
            estudio.cancelarRetorno(retorno.getId());

            System.out.println("Retorno cancelado com sucesso!");
        } catch (RegistroNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (OperacaoInvalidaException e) {
            System.out.println("Operação inválida: " + e.getMessage());
        }
    }

    private void menuRelatorios() {
        int opcao;

        do {
            System.out.println("\n===== RELATÓRIOS =====");
            System.out.println("1. Histórico completo do cliente");
            System.out.println("2. Agenda de profissional por data");
            System.out.println("3. Próximos atendimentos");
            System.out.println("4. Tempo até a próxima sessão");
            System.out.println("5. Faturamento por profissional");
            System.out.println("6. Procedimentos mais realizados");
            System.out.println("7. Retornos pendentes");
            System.out.println("8. Orçamentos pendentes e vencidos");
            System.out.println("0. Voltar");

            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    relatorioHistoricoCliente();
                    break;

                case 2:
                    relatorioAgendaProfissional();
                    break;

                case 3:
                    listarProximosAgendamentos();
                    break;

                case 4:
                    relatorioTempoProximaSessao();
                    break;

                case 5:
                    relatorioFaturamento();
                    break;

                case 6:
                    relatorioProcedimentos();
                    break;

                case 7:
                    listarRetornosPendentes();
                    break;

                case 8:
                    relatorioOrcamentos();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void relatorioHistoricoCliente() {
        Cliente cliente = selecionarCliente();
        if (cliente == null) {
            return;
        }

        ArrayList<Sessao> sessoes
                = relatorios.sessoesDoCliente(cliente.getId());

        System.out.println("\n--- Histórico de " + cliente.getNome() + " ---");

        if (sessoes.isEmpty()) {
            System.out.println(
                    "Nenhuma sessão registrada para este cliente.");
            return;
        }

        double total = 0;

        for (int i = 0; i < sessoes.size(); i++) {
            Sessao sessao = sessoes.get(i);

            System.out.println((i + 1) + ". "
                    + sessao.getRealizadoEm().format(formatoDataHora)
                    + " | Profissional: "
                    + sessao.getAgendamento().getProfissional().getNome());

            for (ItemSessao item : sessao.getItens()) {
                System.out.println("   - " + item.getQuantidade() + "x "
                        + item.getProcedimento().getNome()
                        + " | R$ " + formatarValor(item.getSubtotal()));
            }

            System.out.println("   Valor final: R$ "
                    + formatarValor(sessao.getValorFinal()));

            total += sessao.getValorFinal();
        }

        System.out.println("Total gasto: R$ " + formatarValor(total));
    }

    private void relatorioSessoesProfissional() {
        Profissional profissional = selecionarProfissional();
        if (profissional == null) {
            return;
        }

        ArrayList<Sessao> sessoes
                = relatorios.sessoesDoProfissional(profissional.getId());

        System.out.println("\n--- Sessões de " + profissional.getNome()
                + " ---");

        if (sessoes.isEmpty()) {
            System.out.println(
                    "Nenhuma sessão registrada para este profissional.");
            return;
        }

        double total = 0;
        double totalComissao = 0;

        for (int i = 0; i < sessoes.size(); i++) {
            Sessao sessao = sessoes.get(i);

            System.out.println((i + 1) + ". "
                    + sessao.getRealizadoEm().format(formatoDataHora)
                    + " | Cliente: "
                    + sessao.getAgendamento().getCliente().getNome());

            for (ItemSessao item : sessao.getItens()) {
                System.out.println("   - " + item.getQuantidade() + "x "
                        + item.getProcedimento().getNome()
                        + " | R$ " + formatarValor(item.getSubtotal()));
            }

            System.out.println("   Valor final: R$ "
                    + formatarValor(sessao.getValorFinal())
                    + " | Comissão: R$ "
                    + formatarValor(sessao.getComissao()));

            total += sessao.getValorFinal();
            totalComissao += sessao.getComissao();
        }

        System.out.println("Total faturado: R$ " + formatarValor(total));
        System.out.println("Total de comissão: R$ "
                + formatarValor(totalComissao));
    }

    private void relatorioAgendaProfissional() {
        Profissional profissional = selecionarProfissional();
        if (profissional == null) {
            return;
        }

        LocalDate data = leitor.lerData("Data (dd/MM/yyyy): ");
        if (data == null) {
            mensagemCancelada();
            return;
        }

        ArrayList<Agendavel> agenda
                = relatorios.agendaDoProfissional(profissional.getId(), data);

        System.out.println("\n--- Agenda de " + profissional.getNome()
                + " em " + data.format(formatoData) + " ---");

        if (agenda.isEmpty()) {
            System.out.println("Nenhum atendimento nesta data.");
            return;
        }

        for (int i = 0; i < agenda.size(); i++) {
            Agendavel agendavel = agenda.get(i);

            if (agendavel instanceof Agendamento) {
                Agendamento agendamento = (Agendamento) agendavel;

                System.out.println((i + 1) + ". "
                        + agendamento.getInicio().format(formatoDataHora)
                        + " | Agendamento | Cliente: "
                        + agendamento.getCliente().getNome()
                        + " | Status: "
                        + agendamento.getStatus().getDescricao()
                        + " | Valor: R$ "
                        + formatarValor(agendamento.getValorCombinado()));
            } else {
                Retorno retorno = (Retorno) agendavel;

                System.out.println((i + 1) + ". "
                        + retorno.getInicio().format(formatoDataHora)
                        + " | Retorno | Cliente: "
                        + retorno.getSessao().getAgendamento().getCliente()
                                .getNome()
                        + " | Status: "
                        + retorno.getStatus().getDescricao());
            }
        }
    }

    private void relatorioTempoProximaSessao() {
        Agendamento proximo = relatorios.proximoAgendamento();

        if (proximo == null) {
            System.out.println("Nenhum atendimento futuro agendado.");
            return;
        }

        Duration restante = Duration.between(LocalDateTime.now(),
                proximo.getInicio());

        System.out.println("\n--- Próxima sessão ---");
        System.out.println(proximo.getInicio().format(formatoDataHora)
                + " | Cliente: " + proximo.getCliente().getNome()
                + " | Profissional: "
                + proximo.getProfissional().getNome());
        System.out.println("Tempo restante: " + formatarDuracao(restante));
    }

    private void relatorioFaturamento() {
        ArrayList<Profissional> profissionais = estudio.getProfissionais();

        if (profissionais.isEmpty()) {
            System.out.println("Nenhum profissional cadastrado.");
            return;
        }

        System.out.println("\n--- Faturamento por profissional ---");

        double totalGeral = 0;
        double comissaoGeral = 0;

        for (int i = 0; i < profissionais.size(); i++) {
            Profissional profissional = profissionais.get(i);
            String id = profissional.getId();

            int quantidade
                    = relatorios.quantidadeDeSessoesDoProfissional(id);
            double faturado = relatorios.faturamentoDoProfissional(id);
            double comissao = relatorios.comissaoDoProfissional(id);

            System.out.println((i + 1) + ". " + profissional.getNome()
                    + " (" + String.format("%.2f",
                            profissional.getPercentualComissao()) + "%)"
                    + " | Sessões: " + quantidade
                    + " | Faturado: R$ " + formatarValor(faturado)
                    + " | Comissão: R$ " + formatarValor(comissao)
                    + " | Líquido: R$ "
                    + formatarValor(faturado - comissao));

            totalGeral += faturado;
            comissaoGeral += comissao;
        }

        System.out.println("Total do estúdio: R$ " + formatarValor(totalGeral));
        System.out.println("Equipe recebe: R$ "
                + formatarValor(comissaoGeral));
        System.out.println("Líquido do estúdio: R$ "
                + formatarValor(totalGeral - comissaoGeral));
    }

    private void relatorioProcedimentos() {
        ArrayList<ResumoProcedimento> resumos
                = relatorios.procedimentosMaisRealizados();

        if (resumos.isEmpty()) {
            System.out.println("Nenhum procedimento realizado.");
            return;
        }

        System.out.println("\n--- Procedimentos mais realizados ---");

        for (int i = 0; i < resumos.size(); i++) {
            ResumoProcedimento resumo = resumos.get(i);

            System.out.println((i + 1) + ". "
                    + resumo.getProcedimento().getNome()
                    + " | Tipo: " + resumo.getProcedimento().getTipo()
                    + " | Quantidade: " + resumo.getQuantidade()
                    + " | Total: R$ "
                    + formatarValor(resumo.getValorTotal()));
        }
    }

    private void relatorioOrcamentos() {
        listarOrcamentosPendentes();

        exibirOrcamentos("Orçamentos vencidos",
                "Nenhum orçamento vencido.",
                relatorios.orcamentosVencidos());
    }

    private String formatarValor(double valor) {
        return String.format("%.2f", valor);
    }

    private String formatarDuracao(Duration duracao) {
        long dias = duracao.toDays();
        long horas = duracao.toHoursPart();
        long minutos = duracao.toMinutesPart();

        ArrayList<String> partes = new ArrayList<>();

        if (dias > 0) {
            partes.add(dias + (dias == 1 ? " dia" : " dias"));
        }

        if (horas > 0) {
            partes.add(horas + (horas == 1 ? " hora" : " horas"));
        }

        if (minutos > 0 || partes.isEmpty()) {
            partes.add(minutos + (minutos == 1 ? " minuto" : " minutos"));
        }

        String texto = "";

        for (int i = 0; i < partes.size(); i++) {
            if (i > 0) {
                if (i == partes.size() - 1) {
                    texto += " e ";
                } else {
                    texto += ", ";
                }
            }

            texto += partes.get(i);
        }

        return texto;
    }

    private void menuDados() {
        int opcao;

        do {
            System.out.println("\n===== DADOS DO SISTEMA =====");
            System.out.println("1. Salvar dados");
            System.out.println("2. Carregar dados");
            System.out.println("0. Voltar");

            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    estudio.salvarDados();
                    System.out.println("Dados salvos em dados/.");
                    break;

                case 2:
                    estudio.recarregarDados();
                    System.out.println("Dados recarregados do disco.");
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private Cliente selecionarCliente() {
        ArrayList<Cliente> clientes = estudio.getClientes();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return null;
        }

        System.out.println("\n--- Clientes ---");

        for (int i = 0; i < clientes.size(); i++) {
            Cliente cliente = clientes.get(i);

            System.out.println((i + 1) + ". " + cliente.getNome()
                    + " | CPF: " + cliente.getCpf());
        }

        Integer indice = leitor.lerInteiro(
                "Escolha o cliente (0 para cancelar): ");

        if (indice == null) {
            mensagemCancelada();
            return null;
        }

        if (indice < 1 || indice > clientes.size()) {
            System.out.println("Cliente inválido.");
            return null;
        }

        return clientes.get(indice - 1);
    }

    private Profissional selecionarProfissional() {
        ArrayList<Profissional> profissionais = estudio.getProfissionais();

        if (profissionais.isEmpty()) {
            System.out.println("Nenhum profissional cadastrado.");
            return null;
        }

        System.out.println("\n--- Profissionais ---");

        for (int i = 0; i < profissionais.size(); i++) {
            Profissional profissional = profissionais.get(i);

            System.out.println((i + 1) + ". " + profissional.getNome()
                    + " | Especialidade: "
                    + profissional.getEspecialidade());
        }

        Integer indice = leitor.lerInteiro(
                "Escolha o profissional (0 para cancelar): ");

        if (indice == null) {
            mensagemCancelada();
            return null;
        }

        if (indice < 1 || indice > profissionais.size()) {
            System.out.println("Profissional inválido.");
            return null;
        }

        return profissionais.get(indice - 1);
    }

    private Procedimento selecionarProcedimento() {
        ArrayList<Procedimento> procedimentos = estudio.getProcedimentos();

        if (procedimentos.isEmpty()) {
            System.out.println("Nenhum procedimento cadastrado.");
            return null;
        }

        System.out.println("\n--- Procedimentos ---");

        for (int i = 0; i < procedimentos.size(); i++) {
            Procedimento procedimento = procedimentos.get(i);

            System.out.println((i + 1) + ". " + procedimento.getNome()
                    + " | Tipo: " + procedimento.getTipo()
                    + " | Valor: R$ "
                    + String.format("%.2f", procedimento.calcularValor()));
        }

        Integer indice = leitor.lerInteiro(
                "Escolha o procedimento (0 para cancelar): ");

        if (indice == null) {
            mensagemCancelada();
            return null;
        }

        if (indice < 1 || indice > procedimentos.size()) {
            System.out.println("Procedimento inválido.");
            return null;
        }

        return procedimentos.get(indice - 1);
    }

    private Agendamento selecionarAgendamento() {
        ArrayList<Agendamento> agendamentos = estudio.getAgendamentos();

        if (agendamentos.isEmpty()) {
            System.out.println("Nenhum agendamento cadastrado.");
            return null;
        }

        System.out.println("\n--- Agendamentos ---");

        for (int i = 0; i < agendamentos.size(); i++) {
            Agendamento agendamento = agendamentos.get(i);

            System.out.println((i + 1) + ". "
                    + agendamento.getInicio().format(formatoDataHora)
                    + " | Cliente: " + agendamento.getCliente().getNome()
                    + " | Profissional: "
                    + agendamento.getProfissional().getNome()
                    + " | Status: "
                    + agendamento.getStatus().getDescricao());
        }

        Integer indice = leitor.lerInteiro(
                "Escolha o agendamento (0 para cancelar): ");

        if (indice == null) {
            mensagemCancelada();
            return null;
        }

        if (indice < 1 || indice > agendamentos.size()) {
            System.out.println("Agendamento inválido.");
            return null;
        }

        return agendamentos.get(indice - 1);
    }

    private Sessao selecionarSessao() {
        ArrayList<Sessao> sessoes = estudio.getSessoes();

        if (sessoes.isEmpty()) {
            System.out.println("Nenhuma sessão registrada.");
            return null;
        }

        System.out.println("\n--- Sessões ---");

        for (int i = 0; i < sessoes.size(); i++) {
            Sessao sessao = sessoes.get(i);

            System.out.println((i + 1) + ". "
                    + sessao.getRealizadoEm().format(formatoDataHora)
                    + " | Cliente: "
                    + sessao.getAgendamento().getCliente().getNome()
                    + " | Valor final: R$ "
                    + String.format("%.2f", sessao.getValorFinal()));
        }

        Integer indice = leitor.lerInteiro(
                "Escolha a sessão (0 para cancelar): ");

        if (indice == null) {
            mensagemCancelada();
            return null;
        }

        if (indice < 1 || indice > sessoes.size()) {
            System.out.println("Sessão inválida.");
            return null;
        }

        return sessoes.get(indice - 1);
    }

    private Orcamento selecionarOrcamento() {
        ArrayList<Orcamento> orcamentos = estudio.getOrcamentos();

        if (orcamentos.isEmpty()) {
            System.out.println("Nenhum orçamento cadastrado.");
            return null;
        }

        System.out.println("\n--- Orçamentos ---");

        for (int i = 0; i < orcamentos.size(); i++) {
            Orcamento orcamento = orcamentos.get(i);

            System.out.println((i + 1) + ". "
                    + orcamento.getCliente().getNome()
                    + " | Criado em: "
                    + orcamento.getCriadoEm().format(formatoData)
                    + " | Total: R$ "
                    + String.format("%.2f", orcamento.getTotal())
                    + " | Status: " + orcamento.getStatus());
        }

        Integer indice = leitor.lerInteiro(
                "Escolha o orçamento (0 para cancelar): ");

        if (indice == null) {
            mensagemCancelada();
            return null;
        }

        if (indice < 1 || indice > orcamentos.size()) {
            System.out.println("Orçamento inválido.");
            return null;
        }

        return orcamentos.get(indice - 1);
    }

    private Retorno selecionarRetorno() {
        ArrayList<Retorno> retornos = estudio.getRetornos();

        if (retornos.isEmpty()) {
            System.out.println("Nenhum retorno cadastrado.");
            return null;
        }

        System.out.println("\n--- Retornos ---");

        for (int i = 0; i < retornos.size(); i++) {
            Retorno retorno = retornos.get(i);

            System.out.println((i + 1) + ". "
                    + retorno.getInicio().format(formatoDataHora)
                    + " | Cliente: "
                    + retorno.getSessao().getAgendamento().getCliente()
                            .getNome()
                    + " | Status: "
                    + retorno.getStatus().getDescricao());
        }

        Integer indice = leitor.lerInteiro(
                "Escolha o retorno (0 para cancelar): ");

        if (indice == null) {
            mensagemCancelada();
            return null;
        }

        if (indice < 1 || indice > retornos.size()) {
            System.out.println("Retorno inválido.");
            return null;
        }

        return retornos.get(indice - 1);
    }

    private void mensagemCancelada() {
        System.out.println("Operação cancelada.");
    }
}
