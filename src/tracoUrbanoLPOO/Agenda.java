package tracoUrbanoLPOO;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Agenda {
    private ArrayList<Agendavel> agendaveis;

    public Agenda() {
        this.agendaveis = new ArrayList<>();
    }

    public void adicionar(Agendavel agendavel) throws ConflitoHorarioException {
        if (agendavel == null) {
            throw new IllegalArgumentException("O horário do atendimento é obrigatório.");
        }

        if (verificarConflito(agendavel.getInicio(), agendavel.getDuracao())) {
            throw new ConflitoHorarioException("Já existe um atendimento nesse horário para o profissional.");
        }

        agendaveis.add(agendavel);
    }

    public void remover(Agendavel agendavel) {
        agendaveis.remove(agendavel);
    }

    public ArrayList<Agendavel> consultarPorData(LocalDate data) {//TODO remover
        ArrayList<Agendavel> resultados = new ArrayList<>();

        for (Agendavel agendavel : agendaveis) {
            if (agendavel.getInicio().toLocalDate().equals(data)) {
                resultados.add(agendavel);
            }
        }
        return resultados;
    }

    public boolean verificarDisponibilidade(LocalDateTime inicio, Duration duracao) {
        if (inicio == null || duracao == null || duracao.isNegative() || duracao.isZero()) {
            throw new IllegalArgumentException("Horário inválido.");
        }

        return !verificarConflito(inicio, duracao);
    }

    private boolean verificarConflito(LocalDateTime inicio, Duration duracao) {
        for (Agendavel existente : agendaveis) {
            boolean iniciaAntesDoFim = inicio.isBefore(existente.getInicio().plus(existente.getDuracao()));
            boolean terminaDepoisDoInicio = inicio.plus(duracao).isAfter(existente.getInicio());

            if (iniciaAntesDoFim && terminaDepoisDoInicio) {
                return true;
            }
        }

        return false;
    }

    public ArrayList<Agendavel> getAgendaveis() { //TODO remover
        return new ArrayList<>(agendaveis);
    } //TODO remover
}
