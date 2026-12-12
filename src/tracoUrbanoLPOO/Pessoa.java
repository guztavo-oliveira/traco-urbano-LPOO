package tracoUrbanoLPOO;

public abstract class Pessoa {
    private String id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;

    public Pessoa(String id, String nome, String cpf, String telefone, String email) {
        if (id == null || id.isBlank() || nome == null || nome.isBlank()
                || cpf == null || cpf.isBlank() || telefone == null
                || telefone.isBlank() || email == null || email.isBlank()) {
            throw new IllegalArgumentException("Dados da pessoa inválidos.");
        }

        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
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
        if (telefone == null || telefone.isBlank()) {
            throw new IllegalArgumentException("O telefone é obrigatório.");
        }

        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O e-mail é obrigatório.");
        }

        this.email = email;
    }

    public abstract String getPapel();

    public String gerarLinhaArquivo() {
        return id + ";" + nome + ";" + cpf + ";" + telefone + ";" + email;
    }

    public abstract void exibirInformacoes();
}
