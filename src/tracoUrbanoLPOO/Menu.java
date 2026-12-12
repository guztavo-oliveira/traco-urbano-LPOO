package tracoUrbanoLPOO;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Menu {

    private Scanner scanner;
    private LeitorTerminal leitor;
    private Estudio estudio;

    public Menu() {
        this.scanner = new Scanner(System.in);
        this.leitor = new LeitorTerminal(this.scanner);
        this.estudio = new Estudio();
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
                    menuRelatorios();
                    break;

                case 7:
                    menuDados();
                    break;

                case 0:
                    System.out.println("Salvando dados...");
                    // estudio.salvarDados();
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
        System.out.println("6. Relatórios");
        System.out.println("7. Dados do Sistema");
        System.out.println("0. Sair");
        System.out.println("========================================");
    }

    private void menuCadastros() {
        System.out.println("\n===== CADASTROS =====");
        System.out.println("1. Cadastrar cliente");
        System.out.println("2. Cadastrar profissional");
        System.out.println("3. Cadastrar procedimento");
        System.out.println("4. Listar clientes");
        System.out.println("5. Listar profissionais");
        System.out.println("6. Listar procedimentos");
        System.out.println("0. Voltar");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                try {
                    cadastrarCliente();
                } catch (Exception e) {
                    System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
                }
                break;
            case 2:
                try {
                cadastrarProfissional();
                } catch (Exception e) {
                    System.out.println("Erro ao cadastrar profissional: " + e.getMessage());
                }
                break;
            case 3:
                try {
                    cadastrarProcedimento();
                } catch (Exception e) {
                    System.out.println("Erro ao cadastrar procedimento: " + e.getMessage());
                }
                break;
            case 4:
                try {
                    // estudio.listarClientes();
                } catch (Exception e) {
                    System.out.println("Erro ao listar clientes: " + e.getMessage());
                }
                break;
            case 5:
                try {
                    // estudio.listarProfissionais();
                } catch (Exception e) {
                    System.out.println("Erro ao listar profissionais: " + e.getMessage());
                }
                break;
            case 6:
                try {
                    // estudio.listarProcedimentos();
                } catch (Exception e) {
                    System.out.println("Erro ao listar procedimentos: " + e.getMessage());
                }
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    private void cadastrarCliente() {
        System.out.println("Cadastro de cliente (digite 0 para cancelar).");

        String nome = lerCampoObrigatorio("Nome: ");
        if (nome == null) {
            return;
        }

        String cpf = lerCampoObrigatorio("CPF: ");
        if (cpf == null) {
            return;
        }

        String telefone = lerCampoObrigatorio("Telefone: ");
        if (telefone == null) {
            return;
        }

        String email = lerCampoObrigatorio("Email: ");
        if (email == null) {
            return;
        }

        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataNascimento = null;

        while (dataNascimento == null) {
            System.out.print("Data de nascimento (dd/MM/aaaa): ");
            if (!scanner.hasNextLine()) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            String textoData = scanner.nextLine().trim();
            if (textoData.equals("0")) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            try {
                dataNascimento = LocalDate.parse(textoData, formatoData);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato dd/MM/aaaa.");
            }
        }

        Cliente cliente = new Cliente(nome, cpf, email, telefone, dataNascimento);
        estudio.cadastrarCliente(cliente);
    }

    private void cadastrarProfissional() {
        System.out.println("Cadastro de profissional (digite 0 para cancelar).");

        String nome = lerCampoObrigatorio("Nome: ");
        if (nome == null) {
            return;
        }

        String cpf = lerCampoObrigatorio("CPF: ");
        if (cpf == null) {
            return;
        }

        String telefone = lerCampoObrigatorio("Telefone: ");
        if (telefone == null) {
            return;
        }

        String email = lerCampoObrigatorio("Email: ");
        if (email == null) {
            return;
        }

        String especialidade = lerCampoObrigatorio("Especialidade: ");
        if (especialidade == null) {
            return;
        }

        double percentualComissao = -1;
        while (percentualComissao < 0) {
            System.out.print("Percentual de comissão (em %): ");
            if (!scanner.hasNextLine()) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            String textoComissao = scanner.nextLine().trim();
            if (textoComissao.equals("0")) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            try {
                percentualComissao = Double.parseDouble(textoComissao);
                if (percentualComissao < 0) {
                    System.out.println("O percentual de comissão não pode ser negativo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número válido para o percentual de comissão.");
            }
        }

        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataNascimento = null;

        while (dataNascimento == null) {
            System.out.print("Data de nascimento (dd/MM/aaaa): ");
            if (!scanner.hasNextLine()) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            String textoData = scanner.nextLine().trim();
            if (textoData.equals("0")) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            try {
                dataNascimento = LocalDate.parse(textoData, formatoData);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato dd/MM/aaaa.");
            }
        }

        Profissional profissional = new Profissional(nome, cpf, telefone, email, especialidade, percentualComissao);
        estudio.cadastrarProfissional(profissional);
    }

    private void cadastrarProcedimento() {
        System.out.println("Cadastro de procedimento (digite 0 para cancelar).");

        System.out.println("Escolha o tipo de procedimento:");
        System.out.println("1. Tatuagem");
        System.out.println("2. Piercing");
        System.out.println("3. Retoque");
        System.out.print("Opção: ");
        int opcao = -1;
        while (opcao < 1 || opcao > 3) {
            if (!scanner.hasNextLine()) {
                System.out.println("Cadastro cancelado.");
                return;
            }
            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
                if (opcao < 1 || opcao > 3) {
                    System.out.println("Opção inválida. Escolha 1, 2 ou 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Digite um número válido.");
            }
        }

        String nome = lerCampoObrigatorio("Nome do procedimento: ");
        if (nome == null) {
            return;
        }

        double preco = -1;
        while (preco < 0) {
            System.out.print("Valor do procedimento: ");
            if (!scanner.hasNextLine()) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            String textoPreco = scanner.nextLine().trim();
            if (textoPreco.equals("0")) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            try {
                preco = Double.parseDouble(textoPreco);
                if (preco < 0) {
                    System.out.println("O valor não pode ser negativo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número válido para o valor.");
            }
        }

        int duracaoEstimada = 0;
        while (duracaoEstimada <= 0) {
            System.out.print("Duração estimada (em minutos): ");
            if (!scanner.hasNextLine()) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            String textoDuracao = scanner.nextLine().trim();
            if (textoDuracao.equals("0")) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            try {
                duracaoEstimada = Integer.parseInt(textoDuracao);
                if (duracaoEstimada <= 0) {
                    System.out.println("A duração deve ser maior que zero.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número válido para a duração.");
            }
        }

        if (opcao == 1) {
            System.out.println("Este procedimento é uma tatuagem. Informe o tamanho em centímetros:");
            double tamanho = -1;
            while (tamanho < 0) {
                System.out.print("Tamanho (em cm): ");
                if (!scanner.hasNextLine()) {
                    System.out.println("Cadastro cancelado.");
                    return;
                }

                String textoTamanho = scanner.nextLine().trim();
                if (textoTamanho.equals("0")) {
                    System.out.println("Cadastro cancelado.");
                    return;
                }

                try {
                    tamanho = Double.parseDouble(textoTamanho);
                    if (tamanho < 0) {
                        System.out.println("O tamanho não pode ser negativo.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Valor inválido. Digite um número válido para o tamanho.");
                }
            }

            System.out.println("Este procedimento é uma tatuagem. Deseja que seja colorida? (s/n)");
            boolean colorida = false;
            while (true) {
                if (!scanner.hasNextLine()) {
                    System.out.println("Cadastro cancelado.");
                    return;
                }

                String resposta = scanner.nextLine().trim().toLowerCase();
                if (resposta.equals("0")) {
                    System.out.println("Cadastro cancelado.");
                    return;
                }

                if (resposta.equalsIgnoreCase("s")) {
                    colorida = true;
                    break;
                } else if (resposta.equalsIgnoreCase("n")) {
                    colorida = false;
                    break;
                } else {
                    System.out.println("Opção inválida. Digite 's' para sim ou 'n' para não.");
                }
            }

            Duration duracao = Duration.ofMinutes(duracaoEstimada);
            Tatuagem tatuagem = new Tatuagem(nome, preco, duracao, tamanho, colorida);
            estudio.cadastrarProcedimento(tatuagem);
        } else if (opcao == 2) {
            System.out.println("Este procedimento é um piercing. Informe o valor da joia:");
            double valorJoia = -1;
            while (valorJoia < 0) {
                System.out.print("Valor da joia: ");
                if (!scanner.hasNextLine()) {
                    System.out.println("Cadastro cancelado.");
                    return;
                }

                String textoValorJoia = scanner.nextLine().trim();
                if (textoValorJoia.equals("0")) {
                    System.out.println("Cadastro cancelado.");
                    return;
                }

                try {
                    valorJoia = Double.parseDouble(textoValorJoia);
                    if (valorJoia < 0) {
                        System.out.println("O valor da joia não pode ser negativo.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Valor inválido. Digite um número válido para o valor da joia.");
                }
            }

            Duration duracao = Duration.ofMinutes(duracaoEstimada);
            Piercing piercing = new Piercing(nome, preco, duracao, valorJoia);
            estudio.cadastrarProcedimento(piercing);
        } else if (opcao == 3) {
            System.out.println("Este procedimento é um retoque. Informe o valor do retoque:");
            double valorRetoque = -1;
            while (valorRetoque < 0) {
                System.out.print("Valor do retoque: ");
                if (!scanner.hasNextLine()) {
                    System.out.println("Cadastro cancelado.");
                    return;
                }

                String textoValorRetoque = scanner.nextLine().trim();
                if (textoValorRetoque.equals("0")) {
                    System.out.println("Cadastro cancelado.");
                    return;
                }

                try {
                    valorRetoque = Double.parseDouble(textoValorRetoque);
                    if (valorRetoque < 0) {
                        System.out.println("O valor do retoque não pode ser negativo.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Valor inválido. Digite um número válido para o valor do retoque.");
                }
            }

            String descricao = lerCampoObrigatorio("Descrição do retoque: ");
            if (descricao == null) {
                return;
            }

            Duration duracao = Duration.ofMinutes(duracaoEstimada);
            Retoque retoque = new Retoque(nome, valorRetoque, duracao, descricao);
            estudio.cadastrarProcedimento(retoque);
        }
    }

    private String lerCampoObrigatorio(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            if (!scanner.hasNextLine()) {
                System.out.println("Cadastro cancelado.");
                return null;
            }

            String valor = scanner.nextLine().trim();
            if (valor.equals("0")) {
                System.out.println("Cadastro cancelado.");
                return null;
            }

            if (!valor.isEmpty()) {
                return valor;
            }

            System.out.println("Este campo é obrigatório.");
        }
    }

    private void menuAgendamentos() {
        System.out.println("\n===== AGENDAMENTOS =====");
        System.out.println("1. Realizar agendamento");
        System.out.println("2. Cancelar agendamento");
        System.out.println("3. Listar agendamentos");
        System.out.println("4. Consultar disponibilidade");
        System.out.println("5. Consultar próximos agendamentos");
        System.out.println("0. Voltar");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                estudio.realizarAgendamento();
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    private void menuSessoes() {
        System.out.println("\n===== SESSÕES =====");
        System.out.println("1. Registrar sessão realizada");
        System.out.println("2. Histórico de sessões por cliente");
        System.out.println("3. Consultar sessões por profissional");
        System.out.println("0. Voltar");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    private void menuOrcamentos() {
        System.out.println("\n===== ORÇAMENTOS =====");
        System.out.println("1. Criar orçamento");
        System.out.println("2. Consultar orçamentos");
        System.out.println("3. Aprovar orçamento");
        System.out.println("4. Recusar orçamento");
        System.out.println("5. Consultar orçamentos pendentes");
        System.out.println("0. Voltar");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    private void menuRetornos() {
        System.out.println("\n===== RETORNOS =====");
        System.out.println("1. Agendar retorno");
        System.out.println("2. Consultar retornos pendentes");
        System.out.println("3. Cancelar retorno");
        System.out.println("0. Voltar");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    private void menuRelatorios() {
        System.out.println("\n===== RELATÓRIOS =====");
        System.out.println("1. Histórico completo do cliente");
        System.out.println("2. Agenda de profissional por data");
        System.out.println("3. Próximos atendimentos");
        System.out.println("4. Tempo até a próxima sessão");
        System.out.println("5. Faturamento por profissional");
        System.out.println("6. Procedimentos mais realizados");
        System.out.println("7. Retornos pendentes");
        System.out.println("0. Voltar");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    private void menuDados() {
        System.out.println("\n===== DADOS DO SISTEMA =====");
        System.out.println("1. Salvar dados");
        System.out.println("2. Carregar dados");
        System.out.println("0. Voltar");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                break;
            case 2:
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
}
