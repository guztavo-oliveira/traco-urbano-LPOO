package tracoUrbanoLPOO;

import java.util.UUID;

public class ItemSessao {
    private String id;
    private Procedimento procedimento;
    private int quantidade;
    private double valorUnitario;

    public ItemSessao(Procedimento procedimento, int quantidade,
            double valorUnitario) {
        this(UUID.randomUUID().toString(), procedimento, quantidade, valorUnitario);
    }

    public ItemSessao(String id, Procedimento procedimento, int quantidade,
            double valorUnitario) {
        if (id == null || id.isBlank() || procedimento == null || quantidade <= 0
                || valorUnitario < 0) {
            throw new IllegalArgumentException("Dados do item da sessão inválidos.");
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

    public String gerarLinhaArquivo(String sessaoId) {
        return id + ";" + sessaoId + ";" + procedimento.getId() + ";"
                + quantidade + ";" + valorUnitario;
    }
}
