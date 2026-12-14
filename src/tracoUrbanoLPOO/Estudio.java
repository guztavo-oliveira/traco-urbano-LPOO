package tracoUrbanoLPOO;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Estudio {
    private ArrayList<Cliente> clientes;
    private ArrayList<Profissional> profissionais;
    private ArrayList<Procedimento> procedimentos;
    private ArrayList<Agendamento> agendamentos;
    private ArrayList<Sessao> sessoes;
    private ArrayList<Orcamento> orcamentos;
    private ArrayList<Retorno> retornos;
    private EstudioArquivo arquivoDados;

    public Estudio() {
        clientes = new ArrayList<>();
        profissionais = new ArrayList<>();
        procedimentos = new ArrayList<>();
        agendamentos = new ArrayList<>();
        sessoes = new ArrayList<>();
        orcamentos = new ArrayList<>();
        retornos = new ArrayList<>();
        arquivoDados = new EstudioArquivo();
        arquivoDados.carregarDados(clientes, profissionais, procedimentos,
                agendamentos, sessoes, orcamentos, retornos);
    }

    public void cadastrarCliente(Cliente cliente) throws DadosInvalidosException {
        if (cliente == null) {
            throw new DadosInvalidosException("O cliente é obrigatório.");
        }

        if (buscarClientePorCpf(cliente.getCpf()) != null) {
            throw new DadosInvalidosException(
                    "Já existe um cliente cadastrado com este CPF.");
        }

        clientes.add(cliente);
        arquivoDados.salvarCliente(cliente);
    }

    public void cadastrarProfissional(Profissional profissional)
            throws DadosInvalidosException {
        if (profissional == null) {
            throw new DadosInvalidosException("O profissional é obrigatório.");
        }

        if (buscarProfissionalPorCpf(profissional.getCpf()) != null) {
            throw new DadosInvalidosException(
                    "Já existe um profissional cadastrado com este CPF.");
        }

        profissionais.add(profissional);
        arquivoDados.salvarProfissional(profissional);
    }

    public void cadastrarProcedimento(Procedimento procedimento)
            throws DadosInvalidosException {
        if (procedimento == null) {
            throw new DadosInvalidosException("O procedimento é obrigatório.");
        }

        if (buscarProcedimentoPorNome(procedimento.getNome()) != null) {
            throw new DadosInvalidosException(
                    "Já existe um procedimento cadastrado com este nome.");
        }

        procedimentos.add(procedimento);
        arquivoDados.salvarProcedimento(procedimento);
    }

    public Cliente buscarCliente(String id)
            throws RegistroNaoEncontradoException {
        Cliente cliente = buscarClientePorId(id);

        if (cliente == null) {
            throw new RegistroNaoEncontradoException("Cliente não encontrado.");
        }

        return cliente;
    }

    public Profissional buscarProfissional(String id)
            throws RegistroNaoEncontradoException {
        Profissional profissional = buscarProfissionalPorId(id);

        if (profissional == null) {
            throw new RegistroNaoEncontradoException(
                    "Profissional não encontrado.");
        }

        return profissional;
    }

    public Procedimento buscarProcedimento(String id)
            throws RegistroNaoEncontradoException {
        Procedimento procedimento = buscarProcedimentoPorId(id);

        if (procedimento == null) {
            throw new RegistroNaoEncontradoException(
                    "Procedimento não encontrado.");
        }

        return procedimento;
    }

    public Agendamento buscarAgendamento(String id)
            throws RegistroNaoEncontradoException {
        Agendamento agendamento = buscarAgendamentoPorId(id);

        if (agendamento == null) {
            throw new RegistroNaoEncontradoException(
                    "Agendamento não encontrado.");
        }

        return agendamento;
    }

    public Sessao buscarSessao(String id)
            throws RegistroNaoEncontradoException {
        Sessao sessao = buscarSessaoPorId(id);

        if (sessao == null) {
            throw new RegistroNaoEncontradoException("Sessão não encontrada.");
        }

        return sessao;
    }

    public Orcamento buscarOrcamento(String id)
            throws RegistroNaoEncontradoException {
        Orcamento orcamento = buscarOrcamentoPorId(id);

        if (orcamento == null) {
            throw new RegistroNaoEncontradoException(
                    "Orçamento não encontrado.");
        }

        return orcamento;
    }

    public Retorno buscarRetorno(String id)
            throws RegistroNaoEncontradoException {
        Retorno retorno = buscarRetornoPorId(id);

        if (retorno == null) {
            throw new RegistroNaoEncontradoException("Retorno não encontrado.");
        }

        return retorno;
    }

    public void agendar(Agendamento agendamento)
            throws DadosInvalidosException, ConflitoHorarioException {
        if (agendamento == null) {
            throw new DadosInvalidosException("O agendamento é obrigatório.");
        }

        if (agendamento.getInicio().isBefore(LocalDateTime.now())) {
            throw new DadosInvalidosException(
                    "Não é possível agendar em uma data passada.");
        }

        if (agendamento.getStatus() != StatusAgendamento.AGENDADO) {
            throw new DadosInvalidosException(
                    "O agendamento deve estar com status agendado.");
        }

        if (buscarAgendamentoPorId(agendamento.getId()) != null) {
            throw new DadosInvalidosException(
                    "Este agendamento já foi registrado.");
        }

        Profissional profissional = agendamento.getProfissional();
        profissional.getAgenda().adicionar(agendamento);

        agendamentos.add(agendamento);
        arquivoDados.salvarAgendamento(agendamento);
    }

    public void cancelarAgendamento(String id)
            throws RegistroNaoEncontradoException, OperacaoInvalidaException {
        Agendamento agendamento = buscarAgendamento(id);

        if (agendamento.getStatus() != StatusAgendamento.AGENDADO) {
            throw new OperacaoInvalidaException(
                    "Somente agendamentos agendados podem ser cancelados.");
        }

        agendamento.cancelar();
        agendamento.getProfissional().getAgenda().remover(agendamento);
        arquivoDados.reescreverAgendamentos(agendamentos);
    }

    public void registrarSessao(Sessao sessao)
            throws RegistroNaoEncontradoException, OperacaoInvalidaException,
            DadosInvalidosException {
        if (sessao == null || sessao.getAgendamento() == null) {
            throw new DadosInvalidosException(
                    "A sessão e o agendamento são obrigatórios.");
        }

        Agendamento agendamento = buscarAgendamento(
                sessao.getAgendamento().getId());

        if (agendamento.getStatus() != StatusAgendamento.AGENDADO) {
            throw new OperacaoInvalidaException(
                    "O agendamento não está disponível para registrar sessão.");
        }

        if (sessao.getItens().isEmpty()) {
            throw new DadosInvalidosException(
                    "A sessão deve ter pelo menos um item.");
        }

        agendamento.concluir();
        sessoes.add(sessao);
        arquivoDados.salvarSessao(sessao);
        arquivoDados.reescreverAgendamentos(agendamentos);
    }

    public void agendarRetorno(Retorno retorno)
            throws RegistroNaoEncontradoException, ConflitoHorarioException,
            DadosInvalidosException {
        if (retorno == null || retorno.getSessao() == null) {
            throw new DadosInvalidosException(
                    "O retorno e a sessão são obrigatórios.");
        }

        if (retorno.getInicio().isBefore(LocalDateTime.now())) {
            throw new DadosInvalidosException(
                    "Não é possível agendar um retorno em uma data passada.");
        }

        if (retorno.getStatus() != StatusAgendamento.AGENDADO) {
            throw new DadosInvalidosException(
                    "O retorno deve estar com status agendado.");
        }

        Sessao sessao = buscarSessao(retorno.getSessao().getId());
        Profissional profissional = sessao.getAgendamento().getProfissional();
        profissional.getAgenda().adicionar(retorno);

        retornos.add(retorno);
        arquivoDados.salvarRetorno(retorno);
    }

    public void cancelarRetorno(String id)
            throws RegistroNaoEncontradoException, OperacaoInvalidaException {
        Retorno retorno = buscarRetorno(id);

        if (retorno.getStatus() != StatusAgendamento.AGENDADO) {
            throw new OperacaoInvalidaException(
                    "Somente retornos agendados podem ser cancelados.");
        }

        retorno.cancelar();
        retorno.getSessao().getAgendamento().getProfissional()
                .getAgenda().remover(retorno);
        arquivoDados.reescreverRetornos(retornos);
    }

    public void novoOrcamento(Orcamento orcamento)
            throws DadosInvalidosException {
        if (orcamento == null) {
            throw new DadosInvalidosException("O orçamento é obrigatório.");
        }

        if (orcamento.getItens().isEmpty()) {
            throw new DadosInvalidosException(
                    "O orçamento deve ter pelo menos um item.");
        }

        orcamentos.add(orcamento);
        arquivoDados.salvarOrcamento(orcamento);
    }

    public void aprovarOrcamento(String id)
            throws RegistroNaoEncontradoException, OperacaoInvalidaException {
        Orcamento orcamento = buscarOrcamento(id);

        if (orcamento.getStatus() != StatusOrcamento.PENDENTE) {
            throw new OperacaoInvalidaException(
                    "Somente orçamentos pendentes podem ser aprovados.");
        }

        orcamento.aprovar();
        arquivoDados.reescreverOrcamentos(orcamentos);
    }

    public void recusarOrcamento(String id)
            throws RegistroNaoEncontradoException, OperacaoInvalidaException {
        Orcamento orcamento = buscarOrcamento(id);

        if (orcamento.getStatus() != StatusOrcamento.PENDENTE) {
            throw new OperacaoInvalidaException(
                    "Somente orçamentos pendentes podem ser recusados.");
        }

        orcamento.recusar();
        arquivoDados.reescreverOrcamentos(orcamentos);
    }

    public ArrayList<Cliente> getClientes() {
        return new ArrayList<>(clientes);
    }

    public ArrayList<Profissional> getProfissionais() {
        return new ArrayList<>(profissionais);
    }

    public ArrayList<Procedimento> getProcedimentos() {
        return new ArrayList<>(procedimentos);
    }

    public ArrayList<Agendamento> getAgendamentos() {
        return new ArrayList<>(agendamentos);
    }

    public ArrayList<Sessao> getSessoes() {
        return new ArrayList<>(sessoes);
    }

    public ArrayList<Orcamento> getOrcamentos() {
        return new ArrayList<>(orcamentos);
    }

    public ArrayList<Retorno> getRetornos() {
        return new ArrayList<>(retornos);
    }

    public void salvarDados() {
        arquivoDados.salvarDados(clientes, profissionais, procedimentos,
                agendamentos, sessoes, orcamentos, retornos);
    }

    public void recarregarDados() {
        clientes.clear();
        profissionais.clear();
        procedimentos.clear();
        agendamentos.clear();
        sessoes.clear();
        orcamentos.clear();
        retornos.clear();
        arquivoDados.carregarDados(clientes, profissionais, procedimentos,
                agendamentos, sessoes, orcamentos, retornos);
    }

    private Cliente buscarClientePorId(String id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId().equals(id)) {
                return cliente;
            }
        }

        return null;
    }

    private Profissional buscarProfissionalPorId(String id) {
        for (Profissional profissional : profissionais) {
            if (profissional.getId().equals(id)) {
                return profissional;
            }
        }

        return null;
    }

    private Procedimento buscarProcedimentoPorId(String id) {
        for (Procedimento procedimento : procedimentos) {
            if (procedimento.getId().equals(id)) {
                return procedimento;
            }
        }

        return null;
    }

    private Agendamento buscarAgendamentoPorId(String id) {
        for (Agendamento agendamento : agendamentos) {
            if (agendamento.getId().equals(id)) {
                return agendamento;
            }
        }

        return null;
    }

    private Sessao buscarSessaoPorId(String id) {
        for (Sessao sessao : sessoes) {
            if (sessao.getId().equals(id)) {
                return sessao;
            }
        }

        return null;
    }

    private Orcamento buscarOrcamentoPorId(String id) {
        for (Orcamento orcamento : orcamentos) {
            if (orcamento.getId().equals(id)) {
                return orcamento;
            }
        }

        return null;
    }

    private Retorno buscarRetornoPorId(String id) {
        for (Retorno retorno : retornos) {
            if (retorno.getId().equals(id)) {
                return retorno;
            }
        }

        return null;
    }

    private Cliente buscarClientePorCpf(String cpf) {
        for (Cliente cliente : clientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }

        return null;
    }

    private Profissional buscarProfissionalPorCpf(String cpf) {
        for (Profissional profissional : profissionais) {
            if (profissional.getCpf().equals(cpf)) {
                return profissional;
            }
        }

        return null;
    }

    private Procedimento buscarProcedimentoPorNome(String nome) {
        for (Procedimento procedimento : procedimentos) {
            if (procedimento.getNome().equals(nome)) {
                return procedimento;
            }
        }

        return null;
    }
}
