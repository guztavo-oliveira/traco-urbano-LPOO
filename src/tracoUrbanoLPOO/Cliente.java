package tracoUrbanoLPOO;

import java.time.LocalDate;
import java.util.UUID;

public class Cliente extends Pessoa {
    private LocalDate dataNascimento;

    public Cliente(String nome, String cpf, String email, String telefone, LocalDate dataNascimento) {
        this(UUID.randomUUID().toString(), nome, cpf, telefone, email, dataNascimento);
    }

    public Cliente(String id, String nome, String cpf, String telefone, String email, LocalDate dataNascimento) {
        super(id, nome, cpf, telefone, email);
        if (dataNascimento == null || dataNascimento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data de nascimento inválida.");
        }

        this.dataNascimento = dataNascimento;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String gerarLinhaArquivo() {
        return super.gerarLinhaArquivo() + ";" + dataNascimento;
    }
}
