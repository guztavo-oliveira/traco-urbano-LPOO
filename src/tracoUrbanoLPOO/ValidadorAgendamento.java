package tracoUrbanoLPOO;

import java.util.ArrayList;

public class ValidadorAgendamento {
    public void validar(Agendavel agendavel, ArrayList<Agendavel> agendaveis)
            throws ConflitoHorarioException {
        if (agendavel == null) {
            throw new IllegalArgumentException("O horário do atendimento é obrigatório.");
        }

        if (verificarConflito(agendavel, agendaveis)) {
            throw new ConflitoHorarioException(
                    "Já existe um atendimento nesse horário para o profissional.");
        }
    }

    public boolean verificarConflito(Agendavel agendavel,
            ArrayList<Agendavel> agendaveis) {
        for (Agendavel existente : agendaveis) {
            boolean iniciaAntesDoFim = agendavel.getInicio()
                    .isBefore(existente.getInicio().plus(existente.getDuracao()));
            boolean terminaDepoisDoInicio = agendavel.getInicio()
                    .plus(agendavel.getDuracao()).isAfter(existente.getInicio());

            if (iniciaAntesDoFim && terminaDepoisDoInicio) {
                return true;
            }
        }

        return false;
    }
}
