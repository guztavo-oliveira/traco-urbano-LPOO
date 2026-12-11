package tracoUrbanoLPOO;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.UUID;

public class Estudio {
    private ArrayList<Cliente> clientes;
    private ArrayList<Profissional> profissionais;
    private ArrayList<Procedimento> procedimentos;
    private ArrayList<Agendamento> agendamentos;
   /* private ArrayList<Sessao> sessoes;
    private ArrayList<Orcamento> orcamentos;
    private ArrayList<Retorno> retornos; */
    private Scanner scanner = new Scanner(System.in);

    public Estudio() {
        clientes = new ArrayList<>();
        profissionais = new ArrayList<>();
        procedimentos = new ArrayList<>();
        agendamentos = new ArrayList<>();
        /* sessoes = new ArrayList<>();
        orcamentos = new ArrayList<>();
        retornos = new ArrayList<>(); */
    }

    public void cadastrarCliente() throws IOException {
        Path path = Paths.get("clientes.txt");
        System.out.println("Digite o nome do cliente:");
        if (!scanner.hasNextLine()) {
            System.out.println("Entrada inválida. Por favor, digite um nome válido.");
            return;
        }
        String nome = scanner.nextLine();
        System.out.println("Digite o CPF do cliente:");
        if (!scanner.hasNextLine()) {
            System.out.println("Entrada inválida. Por favor, digite um CPF válido.");
            return;
        }
        String cpf = scanner.nextLine();
        System.out.println("Digite o telefone do cliente:");
        if (!scanner.hasNextLine()) {
            System.out.println("Entrada inválida. Por favor, digite um telefone válido.");
            return;
        }
        String telefone = scanner.nextLine();
        System.out.println("Digite o email do cliente:");
        if (!scanner.hasNextLine()) {
            System.out.println("Entrada inválida. Por favor, digite um email válido.");
            return;
        }
        String email = scanner.nextLine();
        System.out.println("Digite a data de nascimento do cliente (YYYY-MM-DD):");
        if (!scanner.hasNextLine()) {
            System.out.println("Entrada inválida. Por favor, digite uma data de nascimento válida.");
            return;
        }
        String dataNascimentoStr = scanner.nextLine();
        LocalDate dataNascimento = LocalDate.parse(dataNascimentoStr);
        Cliente cliente = new Cliente(nome, cpf, telefone, email, dataNascimento);
        clientes.add(cliente);
        cliente.exibirInformacoes();
        Files.write(path, cliente.toString().getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND, StandardOpenOption.CREATE);
        System.out.println("Cliente cadastrado com sucesso!");

    }

   /*  public void cadastrarProfissional() throws IOException {
        Path path = Paths.get("profissionais.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE, StandardCharsets.UTF_8)) {
            System.out.println("Digite o nome do profissional:");
            String nome = scanner.nextLine();
            System.out.println("Digite o CPF do profissional:");
            String cpf = scanner.nextLine();
            System.out.println("Digite o telefone do profissional:");
            String telefone = scanner.nextLine();
            System.out.println("Digite o email do profissional:");
            String email = scanner.nextLine();
            System.out.println("Digite a especialidade do profissional:");
            String especialidade = scanner.nextLine();
            System.out.println("Digite o percentual de comissão do profissional:");
            double percentualComissao = scanner.nextDouble();
            Profissional profissional = new Profissional(nome, cpf, telefone, email, especialidade, percentualComissao);
            profissionais.add(profissional);
            writer.write(profissional.toString());
            writer.newLine();
            System.out.println("Profissional cadastrado com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao cadastrar profissional: " + e.getMessage());
        }
    }

    public void cadastrarProcedimento() {
        Path path = Paths.get("procedimentos.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE, StandardCharsets.UTF_8)) {
            System.out.println("Digite o nome do procedimento:");
            String nome = scanner.nextLine();
            Procedimento procedimento = new Procedimento(nome);
            procedimentos.add(procedimento);
            writer.write(procedimento.toString());
            writer.newLine();
            System.out.println("Procedimento cadastrado com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao cadastrar procedimento: " + e.getMessage());
        }
    }

    public void agendar(Agendamento agendamento) {
        Path path = Paths.get("agendamentos.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE, StandardCharsets.UTF_8)) {
            System.out.println("Digite o nome do cliente:");
            String nomeCliente = scanner.nextLine();
            System.out.println("Digite o nome do profissional:");
            String nomeProfissional = scanner.nextLine();
            System.out.println("Digite a data do agendamento:");
            String data = scanner.nextLine();
            Agendamento agendamento = new Agendamento(nomeCliente, nomeProfissional, data);
            // Implementação do agendamento
            writer.write(agendamento.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Erro ao agendar: " + e.getMessage());
        }
    }

    public void registrarSessao(Agendamento agendamento, Sessao sessao) {
        Path path = Paths.get("sessoes.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE, StandardCharsets.UTF_8)) {
            // Implementação do registro de sessão
            writer.write(sessao.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Erro ao registrar sessão: " + e.getMessage());
        }
    }

    public void cancelarAgendamento(Agendamento agendamento) {
        Path path = Paths.get("agendamentos_cancelados.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE, StandardCharsets.UTF_8)) {
            // Implementação do cancelamento de agendamento
            writer.write(agendamento.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Erro ao cancelar agendamento: " + e.getMessage());
        }
    }

    public void novoOrcamento(Orcamento orcamento) {
        Path path = Paths.get("orcamentos.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE, StandardCharsets.UTF_8)) {
            // Implementação do novo orçamento
            writer.write(orcamento.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Erro ao criar orçamento: " + e.getMessage());
        }
    }

    public void aprovarOrcamento(Orcamento orcamento) {
        Path path = Paths.get("orcamentos_aprovados.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE, StandardCharsets.UTF_8)) {
            // Implementação da aprovação de orçamento
            writer.write(orcamento.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Erro ao aprovar orçamento: " + e.getMessage());
        }
    } */

    public void buscarCliente(String nome) {
        // Implementação da busca de cliente
    }

    public void buscarProfissional(String nome) {
        // Implementação da busca de profissional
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
