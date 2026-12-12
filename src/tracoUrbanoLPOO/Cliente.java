package tracoUrbanoLPOO;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

public class Cliente extends Pessoa {
    private LocalDate dataNascimento;

    public Cliente(String nome, String cpf, String email, String telefone, LocalDate dataNascimento) {
        this(UUID.randomUUID().toString(), nome, cpf, telefone, email, dataNascimento);
    }

    public Cliente(String id, String nome, String cpf, String telefone,
            String email, LocalDate dataNascimento) {
        super(id, nome, cpf, telefone, email);
        if (dataNascimento == null || dataNascimento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data de nascimento inválida.");
        }
        this.dataNascimento = dataNascimento;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public int getIdade() {
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    @Override
    public String getPapel() {
        return "Cliente";
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Email: " + getEmail());
        System.out.println("Telefone: " + getTelefone());
        System.out.println("Data de Nascimento: " + dataNascimento);
    }

    public String gerarLinhaArquivo() {
        return super.gerarLinhaArquivo() + ";" + dataNascimento;
    }

    @Override
    public String toString() {
        return "{" +
                "id='" + getId() + '\'' +
                ", nome='" + getNome() + '\'' +
                ", cpf='" + getCpf() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", telefone='" + getTelefone() + '\'' +
                ", dataNascimento=" + dataNascimento +
                '}';
    }
}
