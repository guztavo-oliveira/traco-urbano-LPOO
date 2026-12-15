package tracoUrbanoLPOO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;

public class Relatorios {
    private Estudio estudio;

    public Relatorios(Estudio estudio) {
        if (estudio == null) {
            throw new IllegalArgumentException("O estúdio é obrigatório.");
        }

        this.estudio = estudio;
    }

    public ArrayList<Sessao> sessoesDoCliente(String clienteId) {
        ArrayList<Sessao> sessoes = new ArrayList<>();

        if (clienteId == null) {
            return sessoes;
        }

        for (Sessao sessao : estudio.getSessoes()) {
            Cliente cliente = sessao.getAgendamento().getCliente();

            if (cliente.getId().equals(clienteId)) {
                sessoes.add(sessao);
            }
        }

        ordenarSessoesPorData(sessoes);
        return sessoes;
    }

    public ArrayList<Sessao> sessoesDoProfissional(String profissionalId) {
        ArrayList<Sessao> sessoes = new ArrayList<>();

        if (profissionalId == null) {
            return sessoes;
        }

        for (Sessao sessao : estudio.getSessoes()) {
            Profissional profissional = sessao.getAgendamento().getProfissional();

            if (profissional.getId().equals(profissionalId)) {
                sessoes.add(sessao);
            }
        }

        ordenarSessoesPorData(sessoes);
        return sessoes;
    }

    public ArrayList<Agendavel> agendaDoProfissional(String profissionalId, LocalDate data) {
        ArrayList<Agendavel> agenda = new ArrayList<>();

        if (profissionalId == null || data == null) {
            return agenda;
        }

        for (Agendamento agendamento : estudio.getAgendamentos()) {
            boolean mesmoProfissional = agendamento.getProfissional().getId().equals(profissionalId);
            boolean mesmoDia = agendamento.getInicio().toLocalDate().equals(data);
            boolean cancelado = agendamento.getStatus() == StatusAgendamento.CANCELADO;

            if (mesmoProfissional && mesmoDia && !cancelado) {
                agenda.add(agendamento);
            }
        }

        for (Retorno retorno : estudio.getRetornos()) {
            Profissional profissional = retorno.getSessao().getAgendamento().getProfissional();
            boolean mesmoProfissional = profissional.getId().equals(profissionalId);
            boolean mesmoDia = retorno.getInicio().toLocalDate().equals(data);
            boolean cancelado = retorno.getStatus() == StatusAgendamento.CANCELADO;

            if (mesmoProfissional && mesmoDia && !cancelado) {
                agenda.add(retorno);
            }
        }

        ordenarAgendaveisPorInicio(agenda);
        return agenda;
    }

    public ArrayList<Agendamento> proximosAgendamentos() {
        ArrayList<Agendamento> proximos = new ArrayList<>();
        LocalDateTime agora = LocalDateTime.now();

        for (Agendamento agendamento : estudio.getAgendamentos()) {
            boolean agendado = agendamento.getStatus() == StatusAgendamento.AGENDADO;
            boolean futuro = !agendamento.getInicio().isBefore(agora);

            if (agendado && futuro) {
                proximos.add(agendamento);
            }
        }

        ordenarAgendamentosPorInicio(proximos);
        return proximos;
    }

    public Agendamento proximoAgendamento() {
        ArrayList<Agendamento> proximos = proximosAgendamentos();

        if (proximos.isEmpty()) {
            return null;
        }

        return proximos.get(0);
    }

    public int quantidadeDeSessoesDoProfissional(String profissionalId) {
        return sessoesDoProfissional(profissionalId).size();
    }

    public double faturamentoDoProfissional(String profissionalId) {
        double total = 0;

        for (Sessao sessao : sessoesDoProfissional(profissionalId)) {
            total += sessao.getValorFinal();
        }

        return total;
    }

    public double comissaoDoProfissional(String profissionalId) {
        double total = 0;

        for (Sessao sessao : sessoesDoProfissional(profissionalId)) {
            total += sessao.getComissao();
        }

        return total;
    }

    public ArrayList<ResumoProcedimento> procedimentosMaisRealizados() {
        ArrayList<ResumoProcedimento> resumos = new ArrayList<>();

        for (Sessao sessao : estudio.getSessoes()) {
            for (ItemSessao item : sessao.getItens()) {
                Procedimento procedimento = item.getProcedimento();
                ResumoProcedimento resumo = buscarResumo(resumos, procedimento.getId());

                if (resumo == null) {
                    resumo = new ResumoProcedimento(procedimento);
                    resumos.add(resumo);
                }

                resumo.adicionar(item.getQuantidade(), item.getSubtotal());
            }
        }

        ordenarResumosPorQuantidade(resumos);
        return resumos;
    }

    public ArrayList<Retorno> retornosPendentes() {
        ArrayList<Retorno> pendentes = new ArrayList<>();
        LocalDateTime agora = LocalDateTime.now();

        for (Retorno retorno : estudio.getRetornos()) {
            boolean agendado
                    = retorno.getStatus() == StatusAgendamento.AGENDADO;
            boolean futuro = !retorno.getInicio().isBefore(agora);

            if (agendado && futuro) {
                pendentes.add(retorno);
            }
        }

        ordenarRetornosPorInicio(pendentes);
        return pendentes;
    }

    public ArrayList<Orcamento> orcamentosPendentes() {
        ArrayList<Orcamento> pendentes = new ArrayList<>();

        for (Orcamento orcamento : estudio.getOrcamentos()) {
            if (orcamento.getStatus() == StatusOrcamento.PENDENTE) {
                pendentes.add(orcamento);
            }
        }

        return pendentes;
    }

    public ArrayList<Orcamento> orcamentosVencidos() {
        ArrayList<Orcamento> vencidos = new ArrayList<>();

        for (Orcamento orcamento : estudio.getOrcamentos()) {
            if (orcamento.getStatus() == StatusOrcamento.VENCIDO) {
                vencidos.add(orcamento);
            }
        }

        return vencidos;
    }

    private ResumoProcedimento buscarResumo(ArrayList<ResumoProcedimento> resumos, String procedimentoId) {
        for (ResumoProcedimento resumo : resumos) {
            if (resumo.getProcedimento().getId().equals(procedimentoId)) {
                return resumo;
            }
        }

        return null;
    }

    private void ordenarSessoesPorData(ArrayList<Sessao> sessoes) {
        for (int i = 1; i < sessoes.size(); i++) {
            for (int j = 0; j < sessoes.size() - 1 - i; j++) {
                Sessao atual = sessoes.get(j);
                Sessao proximo = sessoes.get(j + 1);
                if (atual.getAgendamento().getInicio().isAfter(proximo.getAgendamento().getInicio())) {
                    sessoes.set(j, proximo);
                    sessoes.set(j + 1, atual);
                }
            }
        }
    }

    private void ordenarAgendaveisPorInicio(ArrayList<Agendavel> agendaveis) {
        for (int i = 1; i < agendaveis.size(); i++) {
            for (int j = 0; j < agendaveis.size() - 1 - i; j++) {
                Agendavel atual = agendaveis.get(j);
                Agendavel proximo = agendaveis.get(j + 1);
                if (atual.getInicio().isAfter(proximo.getInicio())) {
                    agendaveis.set(j, proximo);
                    agendaveis.set(j + 1, atual);
                }
            }
        }
    }

    private void ordenarAgendamentosPorInicio(
            ArrayList<Agendamento> agendamentos) {
        for (int i = 1; i < agendamentos.size(); i++) {
            for (int j = 0; j < agendamentos.size() - 1 - i; j++) {
                Agendamento atual = agendamentos.get(j);
                Agendamento proximo = agendamentos.get(j + 1);
                if (atual.getInicio().isAfter(proximo.getInicio())) {
                    agendamentos.set(j, proximo);
                    agendamentos.set(j + 1, atual);
                }
            }
        }
    }

    private void ordenarRetornosPorInicio(ArrayList<Retorno> retornos) {
        for (int i = 1; i < retornos.size(); i++) {
            for (int j = 0; j < retornos.size() - 1 - i; j++) {
                Retorno atual = retornos.get(j);
                Retorno proximo = retornos.get(j + 1);
                if (atual.getInicio().isAfter(proximo.getInicio())) {
                    retornos.set(j, proximo);
                    retornos.set(j + 1, atual);
                }
            }
        }
    }

    private void ordenarResumosPorQuantidade(
            ArrayList<ResumoProcedimento> resumos) {
        for (int i = 0; i < resumos.size(); i++) {
            for (int j = 0; j < resumos.size() - 1 - i; j++) {
                ResumoProcedimento atual = resumos.get(j);
                ResumoProcedimento proximo = resumos.get(j + 1);
                if (atual.getQuantidade() < proximo.getQuantidade()) {
                    resumos.set(j, proximo);
                    resumos.set(j + 1, atual);
                }
            }
        }
    }
}
