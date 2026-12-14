package tracoUrbanoLPOO;

import java.util.UUID;

public class ItemOrcamento {
    private String id;
    private Procedimento procedimento;
    private int quantidade;
    private double valorUnitario;

    public ItemOrcamento(Procedimento procedimento, int quantidade,
            double valorUnitario) {
        this(UUID.randomUUID().toString(), procedimento, quantidade, valorUnitario);
    }

    public ItemOrcamento(String id, Procedimento procedimento, int quantidade,
            double valorUnitario) {
        if (id == null || id.isBlank() || procedimento == null || quantidade <= 0
                || valorUnitario < 0) {
            throw new IllegalArgumentException("Dados do item do orçamento inválidos.");
        }

        this.id = id;
        this.procedimento = procedimento;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
    }

    public String getId() {
        return id;
    }

    public Procedimento getProcedimento() {
        return procedimento;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public double getSubtotal() {
        return quantidade * valorUnitario;
    }

    public String gerarLinhaArquivo(String orcamentoId) {
        return id + ";" + orcamentoId + ";" + procedimento.getId() + ";"
                + quantidade + ";" + valorUnitario;
    }
}
