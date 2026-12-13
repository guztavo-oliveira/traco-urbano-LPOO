package tracoUrbanoLPOO;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

public class Agendamento implements Agendavel {
    private String id;
    private LocalDateTime inicio;
    private Duration duracao;
    private double valorCombinado;
    private StatusAgendamento status;
    private Cliente cliente;
    private Profissional profissional;

    public Agendamento(Cliente cliente, Profissional profissional, LocalDateTime inicio, Duration duracao, double valorCombinado, StatusAgendamento status) {
        this(UUID.randomUUID().toString(), cliente, profissional, inicio, duracao,
                valorCombinado, status);
    }

    public Agendamento(String id, Cliente cliente, Profissional profissional,
            LocalDateTime inicio, Duration duracao, double valorCombinado,
            StatusAgendamento status) {
        validarDados(id, cliente, profissional, inicio, duracao,
                valorCombinado, status);
        this.id = id;
        this.cliente = cliente;
        this.profissional = profissional;
        this.inicio = inicio;
        this.duracao = duracao;
        this.valorCombinado = valorCombinado;
        this.status = status;
    }

    private void validarDados(String id, Cliente cliente,
            Profissional profissional, LocalDateTime inicio, Duration duracao,
            double valorCombinado, StatusAgendamento status) {
        if (id == null || id.isBlank() || cliente == null || profissional == null
                || inicio == null || duracao == null
                || duracao.isZero() || duracao.isNegative()
                || valorCombinado < 0 || status == null) {
            throw new IllegalArgumentException("Dados do agendamento inválidos.");
        }
    }

    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public LocalDateTime getFim() {
        return inicio.plus(duracao);
    }

    public boolean conflitaCom(Agendavel outroAgendavel) {
        return inicio.isBefore(outroAgendavel.getInicio().plus(outroAgendavel.getDuracao()))
                && getFim().isAfter(outroAgendavel.getInicio());
    }

    public Duration getTempoRestante() {
        Duration restante = Duration.between(LocalDateTime.now(), inicio);

        if (restante.isNegative()) {
            return Duration.ZERO;
        }

        return restante;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public Duration getDuracao() {
        return duracao;
    }

    public double getValorCombinado() {
        return valorCombinado;
    }

    public StatusAgendamento getStatus() {
        return status;
    }

    public void concluir() {
        if (status == StatusAgendamento.CANCELADO) {
            throw new IllegalStateException("Não é possível concluir um agendamento cancelado.");
        }

        status = StatusAgendamento.CONCLUIDO;
    }

    public String gerarLinhaArquivo() {
        String idCliente = cliente == null ? "" : cliente.getId();
        String idProfissional = profissional == null ? "" : profissional.getId();

        return id + ";" + idCliente + ";" + idProfissional + ";"
                + inicio + ";" + duracao + ";" + valorCombinado + ";" + status.name();
    }

    @Override
    public void cancelar() {
        if (status == StatusAgendamento.CONCLUIDO) {
            throw new IllegalStateException("Não é possível cancelar um agendamento concluído.");
        }

        this.status = StatusAgendamento.CANCELADO;
    }

    public void cancelarAgendamento() {
        cancelar();
    }
}
