package tracoUrbanoLPOO;

public abstract class Pessoa {
    private String id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;

    public Pessoa(String id, String nome, String cpf, String telefone, String email) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("O identificador é obrigatório.");
        }

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }

        if (!cpfValido(cpf)) {
            throw new IllegalArgumentException(
                    "CPF inválido. Informe exatamente 11 números, "
                    + "sem pontos ou traços.");
        }

        if (!telefoneValido(telefone)) {
            throw new IllegalArgumentException(
                    "Telefone inválido. Informe de 10 a 11 números com DDD, "
                    + "sem pontuação.");
        }

        if (!emailValido(email)) {
            throw new IllegalArgumentException(
                    "E-mail inválido. Informe um endereço com '@' "
                    + "e sem espaços.");
        }

        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
    }

    public static boolean cpfValido(String cpf) {
        if (cpf == null || cpf.length() != 11) {
            return false;
        }

        for (int i = 0; i < cpf.length(); i++) {
            char caractere = cpf.charAt(i);

            if (caractere < '0' || caractere > '9') {
                return false;
            }
        }

        return true;
    }

    public static boolean telefoneValido(String telefone) {
        if (telefone == null || telefone.length() != 11) {
            return false;
        }

        for (int i = 0; i < telefone.length(); i++) {
            char caractere = telefone.charAt(i);

            if (caractere < '0' || caractere > '9') {
                return false;
            }
        }

        return true;
    }

    public static boolean emailValido(String email) {
        if (email == null || email.isEmpty() || email.indexOf(' ') >= 0) {
            return false;
        }

        int posicaoArroba = email.indexOf('@');

        return posicaoArroba > 0 && posicaoArroba < email.length() - 1;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }

        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (!telefoneValido(telefone)) {
            throw new IllegalArgumentException(
                    "Telefone inválido. Informe de 10 a 11 números com DDD, "
                    + "sem pontuação.");
        }

        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (!emailValido(email)) {
            throw new IllegalArgumentException(
                    "E-mail inválido. Informe um endereço com '@' "
                    + "e sem espaços.");
        }

        this.email = email;
    }

    public abstract String getPapel();

    public String gerarLinhaArquivo() {
        return id + ";" + nome + ";" + cpf + ";" + telefone + ";" + email;
    }

    public abstract void exibirInformacoes();
}
