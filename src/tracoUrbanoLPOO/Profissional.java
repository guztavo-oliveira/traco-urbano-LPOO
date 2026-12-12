package tracoUrbanoLPOO;

import java.util.UUID;

public class Profissional extends Pessoa {
    private String especialidade;
    private double percentualComissao;
    private Agenda agenda;

    public Profissional(String nome, String cpf, String telefone, String email, String especialidade, double percentualComissao) {
        this(UUID.randomUUID().toString(), nome, cpf, telefone, email,
                especialidade, percentualComissao);
    }

    public Profissional(String id, String nome, String cpf, String telefone,
            String email, String especialidade, double percentualComissao) {
        super(id, nome, cpf, telefone, email);
        if (especialidade == null || especialidade.isBlank()
                || percentualComissao < 0 || percentualComissao > 100) {
            throw new IllegalArgumentException("Dados do profissional inválidos.");
        }

        this.especialidade = especialidade;
        this.percentualComissao = percentualComissao;
        this.agenda = new Agenda();
    }

    public Agenda getAgenda() {
        return agenda;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    @Override
    public String getPapel() {
        return "Profissional";
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public double calcularComissao(double valorServico) {
        if (valorServico < 0) {
            throw new IllegalArgumentException("O valor do serviço não pode ser negativo.");
        }

        return valorServico * percentualComissao / 100;
    }

    public String gerarLinhaArquivo() {
        return super.gerarLinhaArquivo() + ";" + especialidade + ";" + percentualComissao;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Telefone: " + getTelefone());
        System.out.println("Email: " + getEmail());
        System.out.println("Profissão: " + especialidade);
    }
    
}
