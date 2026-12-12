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
        ValidadorAgendamento validador = new ValidadorAgendamento();
        validador.validar(agendavel, agendaveis);
        agendaveis.add(agendavel);
    }

    public void remover(Agendavel agendavel) {
        agendaveis.remove(agendavel);
    }

    public ArrayList<Agendavel> consultarPorData(LocalDate data) {
        ArrayList<Agendavel> resultados = new ArrayList<>();

        for (Agendavel agendavel : agendaveis) {
            if (agendavel.getInicio().toLocalDate().equals(data)) {
                resultados.add(agendavel);
            }
        }
        return resultados;
    }

    public boolean verificarDisponibilidade(LocalDateTime inicio, Duration duracao) {
        Agendavel horarioDesejado = new HorarioDaAgenda(inicio, duracao);
        ValidadorAgendamento validador = new ValidadorAgendamento();
        return !validador.verificarConflito(horarioDesejado, agendaveis);
    }

    public ArrayList<Agendavel> getAgendaveis() {
        return new ArrayList<>(agendaveis);
    }

    private static class HorarioDaAgenda implements Agendavel {
        private LocalDateTime inicio;
        private Duration duracao;

        public HorarioDaAgenda(LocalDateTime inicio, Duration duracao) {
            if (inicio == null || duracao == null || duracao.isNegative()
                    || duracao.isZero()) {
                throw new IllegalArgumentException("Horário inválido.");
            }

            this.inicio = inicio;
            this.duracao = duracao;
        }

        @Override
        public LocalDateTime getInicio() {
            return inicio;
        }

        @Override
        public Duration getDuracao() {
            return duracao;
        }

        @Override
        public void cancelar() {
        }
    }
}
