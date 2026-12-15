package tracoUrbanoLPOO;

public class ResumoProcedimento implements Comparable<ResumoProcedimento> {
    private Procedimento procedimento;
    private int quantidade;
    private double valorTotal;

    public ResumoProcedimento(Procedimento procedimento) {
        if (procedimento == null) {
            throw new IllegalArgumentException("O procedimento é obrigatório.");
        }

        this.procedimento = procedimento;
        this.quantidade = 0;
        this.valorTotal = 0;
    }

    public void adicionar(int quantidade, double valor) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        if (valor < 0) {
            throw new IllegalArgumentException("O valor não pode ser negativo.");
        }

        this.quantidade += quantidade;
        this.valorTotal += valor;
    }

    public Procedimento getProcedimento() {
        return procedimento;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getValorTotal() {
        return valorTotal;
    }
    
    @Override
    public int compareTo(ResumoProcedimento outro) {
        return this.procedimento.getNome().compareTo(outro.procedimento.getNome());
    }
}
