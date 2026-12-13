package tracoUrbanoLPOO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class LeitorTerminal {

    private Scanner scanner;
    private DateTimeFormatter formatoData;
    private DateTimeFormatter formatoDataHora;

    public LeitorTerminal(Scanner scanner) {
        this.scanner = scanner;
        this.formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        this.formatoDataHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    }

    public Integer lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                return null;
            }

            try {
                int valor = Integer.parseInt(entrada);
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Informe um número inteiro válido!");
            }
        }
    }

    public Double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().replace(",", ".");

            if (entrada.equals("0")) {
                return null;
            }

            try {
                double valor = Double.parseDouble(entrada);
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Informe um valor numérico válido!");
            }
        }
    }

    public Double lerDoubleComZeroPadrao(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().replace(",", ".");

            if (entrada.equals("0")) {
                return null;
            }

            if (entrada.isEmpty()) {
                return 0.0;
            }

            try {
                double valor = Double.parseDouble(entrada);
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Informe um valor numérico válido!");
            }
        }
    }

    public Boolean lerSimNao(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().toLowerCase();

            if (entrada.equals("0")) {
                return null;
            }

            if (entrada.equals("s") || entrada.equalsIgnoreCase("sim")) {
                return true;
            }

            if (entrada.equals("n") || entrada.equalsIgnoreCase("nao")
                    || entrada.equals("não")) {
                return false;
            }

            System.out.println("Responda com s ou n.");
        }
    }

    public String lerTextoOpcional(String mensagem) {
        System.out.print(mensagem);
        String entrada = scanner.nextLine().trim();

        if (entrada.equals("0")) {
            return null;
        }

        return entrada;
    }

    public String lerCpf(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                return null;
            }

            if (Pessoa.cpfValido(entrada)) {
                return entrada;
            }

            System.out.println("CPF inválido. Informe exatamente 11 números, "
                    + "sem pontos ou traços.");
        }
    }

    public String lerEmail(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                return null;
            }

            if (Pessoa.emailValido(entrada)) {
                return entrada;
            }

            System.out.println("E-mail inválido. Informe um endereço com '@' "
                    + "e sem espaços.");
        }
    }

    public String lerTelefone(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                return null;
            }

            if (Pessoa.telefoneValido(entrada)) {
                return entrada;
            }

            System.out.println("Telefone inválido.");
        }
    }

    public LocalDate lerData(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                return null;
            }

            try {
                LocalDate data = LocalDate.parse(entrada, formatoData);
                return data;
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida! Use o formato dd/MM/yyyy.");
            }
        }
    }

    public LocalDateTime lerDataHora(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                return null;
            }

            try {
                LocalDateTime dataHora = LocalDateTime.parse(entrada, formatoDataHora);
                return dataHora;
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido! Use dd/MM/yyyy HH:mm.");
            }
        }
    }

    public String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                return null;
            }

            if (!entrada.isEmpty()) {
                return entrada;
            }

            System.out.println("O campo não pode ficar vazio!");
        }
    }
}
