package tracoUrbanoLPOO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

public class Orcamento {
    private String id;
    private Cliente cliente;
    private LocalDate criadoEm;
    private LocalDate validade;
    private double descontoPercentual;
    private StatusOrcamento status;
    private ArrayList<ItemOrcamento> itens;

    public Orcamento(Cliente cliente, LocalDate criadoEm, LocalDate validade,
            double descontoPercentual) {
        this(UUID.randomUUID().toString(), cliente, criadoEm, validade,
                descontoPercentual, StatusOrcamento.PENDENTE);
    }

    public Orcamento(String id, Cliente cliente, LocalDate criadoEm,
            LocalDate validade, double descontoPercentual,
            StatusOrcamento status) {
        if (id == null || id.isBlank() || cliente == null || criadoEm == null
                || validade == null || validade.isBefore(criadoEm)
                || descontoPercentual < 0 || descontoPercentual > 100
                || status == null) {
            throw new IllegalArgumentException("Dados do orçamento inválidos.");
        }

        this.id = id;
        this.cliente = cliente;
        this.criadoEm = criadoEm;
        this.validade = validade;
        this.descontoPercentual = descontoPercentual;
        this.status = status;
        this.itens = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getCriadoEm() {
        return criadoEm;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public double getDescontoPercentual() {
        return descontoPercentual;
    }

    public StatusOrcamento getStatus() {
        atualizarStatusVencido();
        return status;
    }

    public void adicionarItem(ItemOrcamento item) {
        if (item == null) {
            throw new IllegalArgumentException("O item do orçamento é obrigatório.");
        }

        if (status != StatusOrcamento.PENDENTE) {
            throw new IllegalStateException("Só é possível alterar um orçamento pendente.");
        }

        itens.add(item);
    }

    public void adicionarItemCarregado(ItemOrcamento item) {
        if (item == null) {
            throw new IllegalArgumentException("O item do orçamento é obrigatório.");
        }

        itens.add(item);
    }

    public ArrayList<ItemOrcamento> getItens() {
        return new ArrayList<>(itens);
    }

    public double getTotal() {
        double totalItens = 0;

        for (ItemOrcamento item : itens) {
            totalItens += item.getSubtotal();
        }

        double desconto = totalItens * descontoPercentual / 100;
        return totalItens - desconto;
    }

    public void aprovar() {
        atualizarStatusVencido();

        if (status != StatusOrcamento.PENDENTE) {
            throw new IllegalStateException("Somente orçamentos pendentes podem ser aprovados.");
        }

        status = StatusOrcamento.APROVADO;
    }

    public void recusar() {
        atualizarStatusVencido();

        if (status != StatusOrcamento.PENDENTE) {
            throw new IllegalStateException("Somente orçamentos pendentes podem ser recusados.");
        }

        status = StatusOrcamento.RECUSADO;
    }

    public boolean isVencido() {
        atualizarStatusVencido();
        return status == StatusOrcamento.VENCIDO;
    }

    private void atualizarStatusVencido() {
        if (status == StatusOrcamento.PENDENTE
                && LocalDate.now().isAfter(validade)) {
            status = StatusOrcamento.VENCIDO;
        }
    }

    public String gerarLinhaArquivo() {
        return id + ";" + cliente.getId() + ";" + criadoEm + ";" + validade
                + ";" + descontoPercentual + ";" + getStatus().name();
    }
}
