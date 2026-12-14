package tracoUrbanoLPOO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class Sessao {
    private String id;
    private Agendamento agendamento;
    private LocalDateTime realizadoEm;
    private double valorMateriais;
    private double descontoPercentual;
    private String observacoes;
    private ArrayList<ItemSessao> itens;

    public Sessao(Agendamento agendamento, LocalDateTime realizadoEm,
            double valorMateriais, double descontoPercentual, String observacoes) {
        this(UUID.randomUUID().toString(), agendamento, realizadoEm,
                valorMateriais, descontoPercentual, observacoes);
    }

    public Sessao(String id, Agendamento agendamento, LocalDateTime realizadoEm,
            double valorMateriais, double descontoPercentual, String observacoes) {
        if (id == null || id.isBlank() || agendamento == null || realizadoEm == null
                || valorMateriais < 0 || descontoPercentual < 0
                || descontoPercentual > 100) {
            throw new IllegalArgumentException("Dados da sessão inválidos.");
        }

        this.id = id;
        this.agendamento = agendamento;
        this.realizadoEm = realizadoEm;
        this.valorMateriais = valorMateriais;
        this.descontoPercentual = descontoPercentual;
        this.observacoes = observacoes == null ? "" : observacoes;
        this.itens = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public Agendamento getAgendamento() {
        return agendamento;
    }

    public LocalDateTime getRealizadoEm() {
        return realizadoEm;
    }

    public double getValorMateriais() {
        return valorMateriais;
    }

    public double getDescontoPercentual() {
        return descontoPercentual;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void adicionarItem(ItemSessao item) {
        if (item == null) {
            throw new IllegalArgumentException("O item da sessão é obrigatório.");
        }

        itens.add(item);
    }

    public ArrayList<ItemSessao> getItens() {
        return new ArrayList<>(itens);
    }

    public double getValorProcedimentos() {
        double total = 0;

        for (ItemSessao item : itens) {
            total += item.getSubtotal();
        }

        return total;
    }

    public double getValorFinal() {
        double valorBruto = getValorProcedimentos() + valorMateriais;
        double desconto = valorBruto * descontoPercentual / 100;
        return valorBruto - desconto;
    }

    public double getComissao() {
        return agendamento.getProfissional().calcularComissao(getValorFinal());
    }

    public LocalDate getRetornoPrevisto() {
        if (itens.isEmpty()) {
            return null;
        }

        int maiorPrazo = 0;

        for (ItemSessao item : itens) {
            int prazo = item.getProcedimento().getDiasParaRetorno();
            if (prazo > maiorPrazo) {
                maiorPrazo = prazo;
            }
        }

        return realizadoEm.toLocalDate().plusDays(maiorPrazo);
    }

    public String gerarLinhaArquivo() {
        return id + ";" + agendamento.getId() + ";" + realizadoEm + ";"
                + valorMateriais + ";" + descontoPercentual + ";" + observacoes;
    }
}
