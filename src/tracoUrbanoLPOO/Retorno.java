package tracoUrbanoLPOO;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

public class Retorno implements Agendavel {
    private String id;
    private LocalDateTime inicio;
    private Duration duracao;
    private StatusAgendamento status;
    private Sessao sessao;

    public Retorno(Sessao sessao, LocalDateTime inicio, Duration duracao) {
        this(UUID.randomUUID().toString(), sessao, inicio, duracao,
                StatusAgendamento.AGENDADO);
    }

    public Retorno(String id, Sessao sessao, LocalDateTime inicio,
            Duration duracao, StatusAgendamento status) {
        if (id == null || id.isBlank() || sessao == null || inicio == null
                || duracao == null || duracao.isZero() || duracao.isNegative()
                || status == null) {
            throw new IllegalArgumentException("Dados do retorno inválidos.");
        }

        this.id = id;
        this.sessao = sessao;
        this.inicio = inicio;
        this.duracao = duracao;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public Sessao getSessao() {
        return sessao;
    }

    @Override
    public LocalDateTime getInicio() {
        return inicio;
    }

    @Override
    public Duration getDuracao() {
        return duracao;
    }

    public StatusAgendamento getStatus() {
        return status;
    }

    public LocalDateTime getFim() {
        return inicio.plus(duracao);
    }

    @Override
    public void cancelar() {
        if (status == StatusAgendamento.CONCLUIDO) {
            throw new IllegalStateException("Não é possível cancelar um retorno concluído.");
        }

        status = StatusAgendamento.CANCELADO;
    }

    public String gerarLinhaArquivo() {
        return id + ";" + sessao.getId() + ";" + inicio + ";" + duracao + ";"
                + status.name();
    }
}
