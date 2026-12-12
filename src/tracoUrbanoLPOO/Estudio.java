package tracoUrbanoLPOO;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Estudio {
    private ArrayList<Cliente> clientes;
    private ArrayList<Profissional> profissionais;
    private ArrayList<Procedimento> procedimentos;
    private ArrayList<Agendamento> agendamentos;
    private EstudioArquivo arquivoDados;
    private Scanner scanner;

    public Estudio() {
        clientes = new ArrayList<>();
        profissionais = new ArrayList<>();
        procedimentos = new ArrayList<>();
        agendamentos = new ArrayList<>();
        arquivoDados = new EstudioArquivo();
        scanner = new Scanner(System.in);
        arquivoDados.carregarDados(clientes, profissionais, procedimentos, agendamentos);
    }

    public void cadastrarCliente(Cliente cliente) {
        if (cliente == null) {
            System.out.println("Não foi possível cadastrar um cliente vazio.");
            return;
        }

        if (!textoPreenchido(cliente.getNome())
                || !textoPreenchido(cliente.getCpf())
                || !textoPreenchido(cliente.getTelefone())
                || !textoPreenchido(cliente.getEmail())
                || cliente.getDataNascimento() == null) {
            System.out.println("Não foi possível cadastrar: preencha todos os dados do cliente.");
            return;
        }

        if (cliente.getDataNascimento().isAfter(LocalDate.now())) {
            System.out.println("Não foi possível cadastrar: a data de nascimento não pode ser futura.");
            return;
        }

        for (Cliente clienteCadastrado : clientes) {
            if (clienteCadastrado.getCpf().equals(cliente.getCpf())) {
                System.out.println("Já existe um cliente cadastrado com esse CPF.");
                return;
            }
        }

        clientes.add(cliente);
        arquivoDados.salvarCliente(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    public void cadastrarProfissional(Profissional profissional) {
        if (profissional == null) {
            System.out.println("Não foi possível cadastrar um profissional vazio.");
            return;
        }

        if (!textoPreenchido(profissional.getNome())
                || !textoPreenchido(profissional.getCpf())
                || !textoPreenchido(profissional.getTelefone())
                || !textoPreenchido(profissional.getEmail())
                || !textoPreenchido(profissional.getEspecialidade())) {
            System.out.println("Não foi possível cadastrar: preencha todos os dados do profissional.");
            return;
        }

        for (Profissional profissionalCadastrado : profissionais) {
            if (profissionalCadastrado.getCpf().equals(profissional.getCpf())) {
                System.out.println("Já existe um profissional cadastrado com esse CPF.");
                return;
            }
        }

        profissionais.add(profissional);
        arquivoDados.salvarProfissional(profissional);
        System.out.println("Profissional cadastrado com sucesso!");
    }

    public void cadastrarProcedimento(Procedimento procedimento) {
        if (procedimento == null) {
            System.out.println("Não foi possível cadastrar um procedimento vazio.");
            return;
        }

        if (!textoPreenchido(procedimento.getNome())) {
            System.out.println("Não foi possível cadastrar: informe o nome do procedimento.");
            return;
        }

        if (procedimento.getValorBase() < 0) {
            System.out.println("Não foi possível cadastrar: o valor não pode ser negativo.");
            return;
        }

        if (procedimento.getDuracaoEstimada() == null
                || procedimento.getDuracaoEstimada().isZero()
                || procedimento.getDuracaoEstimada().isNegative()) {
            System.out.println("Não foi possível cadastrar: a duração deve ser maior que zero.");
            return;
        }

        procedimentos.add(procedimento);
        arquivoDados.salvarProcedimento(procedimento);
        System.out.println("Procedimento cadastrado com sucesso!");
    }

    public void agendar(Agendamento agendamento) {
        if (agendamento == null) {
            System.out.println("Não foi possível cadastrar um agendamento vazio.");
            return;
        }

        if (agendamento.getInicio() == null
                || agendamento.getDuracao() == null
                || agendamento.getDuracao().isZero()
                || agendamento.getDuracao().isNegative()
                || agendamento.getValorCombinado() < 0
                || agendamento.getStatus() == null) {
            System.out.println("Não foi possível cadastrar: os dados do agendamento são inválidos.");
            return;
        }

        agendamentos.add(agendamento);
        arquivoDados.salvarAgendamento(agendamento);
        System.out.println("Agendamento cadastrado com sucesso!");
    }

    public void buscarCliente(String nome) {
        if (!textoPreenchido(nome)) {
            System.out.println("Informe o nome do cliente para a busca.");
            return;
        }

        for (Cliente cliente : clientes) {
            if (cliente.getNome().equalsIgnoreCase(nome.trim())) {
                cliente.exibirInformacoes();
                return;
            }
        }

        System.out.println("Cliente não encontrado.");
    }

    public void buscarProfissional(String nome) {
        if (!textoPreenchido(nome)) {
            System.out.println("Informe o nome do profissional para a busca.");
            return;
        }

        for (Profissional profissional : profissionais) {
            if (profissional.getNome().equalsIgnoreCase(nome.trim())) {
                profissional.exibirInformacoes();
                return;
            }
        }

        System.out.println("Profissional não encontrado.");
    }

    private boolean textoPreenchido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    public void realizarAgendamento() {
        System.out.println("\n===== REALIZAR AGENDAMENTO =====");
        System.out.println("(Digite 0 a qualquer momento para voltar)");

        if(clientes.isEmpty()){
            System.out.println("Não há clientes cadastrados ainda!");
            return;
        }

        if(profissionais.isEmpty()){
            System.out.println("Não há profissionais cadastrados ainda!");
            return;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime inicio = null;

        while (inicio == null) {
            System.out.print("Data e hora (dd/MM/yyyy HH:mm): ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                System.out.println("Voltando ao menu de agendamentos...");
                return;
            }

            try {
                inicio = LocalDateTime.parse(entrada, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido! Use dd/MM/yyyy HH:mm.");
            }
        }

        long minutos = 0;

        while (minutos <= 0) {
            System.out.print("Duração (em minutos): ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                System.out.println("Voltando ao menu de agendamentos...");
                return;
            }

            try {
                minutos = Long.parseLong(entrada);
                if (minutos < 0) {
                    System.out.println("A duração deve ser maior que zero.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Informe um número válido!");
            }
        }

        Duration duracao = Duration.ofMinutes(minutos);

//        if (!agenda.verificarDisponibilidade(inicio, duracao)) {
//            System.out.println("Horário indisponível! Já existe um agendamento nesse período.");
//            return;
//        }

        double valorCombinado = -1;

        while (valorCombinado < 0) {
            System.out.print("Valor combinado (R$): ");
            String entrada = scanner.nextLine().trim().replace(",", ".");

            if (entrada.equals("0")) {
                System.out.println("Voltando ao menu de agendamentos...");
                return;
            }

            try {
                valorCombinado = Double.parseDouble(entrada);
                if (valorCombinado < 0) {
                    System.out.println("O valor não pode ser negativo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Informe um valor válido!");
            }
        }

        Agendamento novoAgendamento = new Agendamento(null, null, inicio, duracao, valorCombinado, StatusAgendamento.PENDENTE);

        //agenda.adicionarAgendamento(novo);
    }
}
