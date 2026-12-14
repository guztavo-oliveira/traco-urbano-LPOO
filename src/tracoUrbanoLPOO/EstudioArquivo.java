package tracoUrbanoLPOO;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class EstudioArquivo {
    private static final String CABECALHO_CLIENTES
            = "ID;Nome;CPF;Telefone;Email;Data de Nascimento";
    private static final String CABECALHO_PROFISSIONAIS
            = "ID;Nome;CPF;Telefone;Email;Especialidade;Percentual de Comissão";
    private static final String CABECALHO_TATUAGENS
            = "ID;Tipo;Nome;Valor Base;Duração Estimada;Valor Calculado;"
            + "Dias para Retorno;Tamanho (cm);Colorida";
    private static final String CABECALHO_PIERCINGS
            = "ID;Tipo;Nome;Valor Base;Duração Estimada;Valor Calculado;"
            + "Dias para Retorno;Valor da Joia";
    private static final String CABECALHO_RETOQUES
            = "ID;Tipo;Nome;Valor Base;Duração Estimada;Valor Calculado;"
            + "Dias para Retorno;Descrição";
    private static final String CABECALHO_AGENDAMENTOS
            = "ID;Cliente ID;Profissional ID;Início;Duração;Valor Combinado;Status";
    private static final String CABECALHO_SESSOES
            = "ID;Agendamento ID;Realizado Em;Valor Materiais;Desconto;Observações";
    private static final String CABECALHO_ITENS_SESSAO
            = "ID;Sessão ID;Procedimento ID;Quantidade;Valor Unitário";
    private static final String CABECALHO_ORCAMENTOS
            = "ID;Cliente ID;Criado Em;Validade;Desconto;Status";
    private static final String CABECALHO_ITENS_ORCAMENTO
            = "ID;Orçamento ID;Procedimento ID;Quantidade;Valor Unitário";
    private static final String CABECALHO_RETORNOS
            = "ID;Sessão ID;Início;Duração;Status";

    private Path caminhoClientesCsv;
    private Path caminhoProfissionaisCsv;
    private Path caminhoTatuagemCsv;
    private Path caminhoPiercingCsv;
    private Path caminhoRetoqueCsv;
    private Path caminhoAgendamentosCsv;
    private Path caminhoSessoesCsv;
    private Path caminhoItensSessaoCsv;
    private Path caminhoOrcamentosCsv;
    private Path caminhoItensOrcamentoCsv;
    private Path caminhoRetornosCsv;

    public EstudioArquivo() {
        caminhoClientesCsv = Path.of("dados", "clientes.csv");
        caminhoProfissionaisCsv = Path.of("dados", "profissionais.csv");
        caminhoTatuagemCsv = Path.of("dados", "tatuagem.csv");
        caminhoPiercingCsv = Path.of("dados", "piercing.csv");
        caminhoRetoqueCsv = Path.of("dados", "retoque.csv");
        caminhoAgendamentosCsv = Path.of("dados", "agendamentos.csv");
        caminhoSessoesCsv = Path.of("dados", "sessoes.csv");
        caminhoItensSessaoCsv = Path.of("dados", "itens_sessao.csv");
        caminhoOrcamentosCsv = Path.of("dados", "orcamentos.csv");
        caminhoItensOrcamentoCsv = Path.of("dados", "itens_orcamento.csv");
        caminhoRetornosCsv = Path.of("dados", "retornos.csv");

        criarArquivoCsvSeNecessario(caminhoClientesCsv, CABECALHO_CLIENTES);
        criarArquivoCsvSeNecessario(
                caminhoProfissionaisCsv, CABECALHO_PROFISSIONAIS);
        criarArquivoCsvSeNecessario(caminhoTatuagemCsv, CABECALHO_TATUAGENS);
        criarArquivoCsvSeNecessario(caminhoPiercingCsv, CABECALHO_PIERCINGS);
        criarArquivoCsvSeNecessario(caminhoRetoqueCsv, CABECALHO_RETOQUES);
        criarArquivoCsvSeNecessario(
                caminhoAgendamentosCsv, CABECALHO_AGENDAMENTOS);
        criarArquivoCsvSeNecessario(caminhoSessoesCsv, CABECALHO_SESSOES);
        criarArquivoCsvSeNecessario(
                caminhoItensSessaoCsv, CABECALHO_ITENS_SESSAO);
        criarArquivoCsvSeNecessario(
                caminhoOrcamentosCsv, CABECALHO_ORCAMENTOS);
        criarArquivoCsvSeNecessario(
                caminhoItensOrcamentoCsv, CABECALHO_ITENS_ORCAMENTO);
        criarArquivoCsvSeNecessario(caminhoRetornosCsv, CABECALHO_RETORNOS);
    }

    public void carregarDados(
            ArrayList<Cliente> clientes,
            ArrayList<Profissional> profissionais,
            ArrayList<Procedimento> procedimentos,
            ArrayList<Agendamento> agendamentos,
            ArrayList<Sessao> sessoes,
            ArrayList<Orcamento> orcamentos,
            ArrayList<Retorno> retornos) {
        carregarClientes(clientes);
        carregarProfissionais(profissionais);
        carregarTatuagens(procedimentos);
        carregarPiercings(procedimentos);
        carregarRetoques(procedimentos);
        carregarAgendamentos(clientes, profissionais, agendamentos);
        carregarSessoes(agendamentos, sessoes);
        carregarItensSessao(sessoes, procedimentos);
        carregarRetornos(sessoes, retornos);
        carregarOrcamentos(clientes, orcamentos);
        carregarItensOrcamento(orcamentos, procedimentos);
    }

    public void salvarDados(
            ArrayList<Cliente> clientes,
            ArrayList<Profissional> profissionais,
            ArrayList<Procedimento> procedimentos,
            ArrayList<Agendamento> agendamentos,
            ArrayList<Sessao> sessoes,
            ArrayList<Orcamento> orcamentos,
            ArrayList<Retorno> retornos) {
        reescreverClientes(clientes);
        reescreverProfissionais(profissionais);
        reescreverProcedimentos(procedimentos);
        reescreverAgendamentos(agendamentos);
        reescreverSessoes(sessoes);
        reescreverOrcamentos(orcamentos);
        reescreverItensOrcamento(orcamentos);
        reescreverRetornos(retornos);
    }

    public void salvarCliente(Cliente cliente) {
        anexarLinhaCsv(caminhoClientesCsv, cliente.gerarLinhaArquivo());
    }

    public void salvarProfissional(Profissional profissional) {
        anexarLinhaCsv(
                caminhoProfissionaisCsv, profissional.gerarLinhaArquivo());
    }

    public void salvarProcedimento(Procedimento procedimento) {
        if (procedimento instanceof Tatuagem) {
            anexarLinhaCsv(
                    caminhoTatuagemCsv, procedimento.gerarLinhaArquivo());
        } else if (procedimento instanceof Piercing) {
            anexarLinhaCsv(
                    caminhoPiercingCsv, procedimento.gerarLinhaArquivo());
        } else if (procedimento instanceof Retoque) {
            anexarLinhaCsv(
                    caminhoRetoqueCsv, procedimento.gerarLinhaArquivo());
        } else {
            System.out.println("Tipo de procedimento sem arquivo CSV configurado: "
                    + procedimento.getTipo());
        }
    }

    public void salvarAgendamento(Agendamento agendamento) {
        anexarLinhaCsv(
                caminhoAgendamentosCsv, agendamento.gerarLinhaArquivo());
    }

    public void salvarSessao(Sessao sessao) {
        anexarLinhaCsv(caminhoSessoesCsv, sessao.gerarLinhaArquivo());

        for (ItemSessao item : sessao.getItens()) {
            anexarLinhaCsv(
                    caminhoItensSessaoCsv,
                    item.gerarLinhaArquivo(sessao.getId()));
        }
    }

    public void salvarOrcamento(Orcamento orcamento) {
        anexarLinhaCsv(
                caminhoOrcamentosCsv, orcamento.gerarLinhaArquivo());

        for (ItemOrcamento item : orcamento.getItens()) {
            anexarLinhaCsv(
                    caminhoItensOrcamentoCsv,
                    item.gerarLinhaArquivo(orcamento.getId()));
        }
    }

    public void salvarRetorno(Retorno retorno) {
        anexarLinhaCsv(caminhoRetornosCsv, retorno.gerarLinhaArquivo());
    }

    public void reescreverAgendamentos(ArrayList<Agendamento> agendamentos) {
        ArrayList<String> linhas = new ArrayList<>();

        for (Agendamento agendamento : agendamentos) {
            linhas.add(agendamento.gerarLinhaArquivo());
        }

        escreverCsv(caminhoAgendamentosCsv, CABECALHO_AGENDAMENTOS, linhas);
    }

    public void reescreverOrcamentos(ArrayList<Orcamento> orcamentos) {
        ArrayList<String> linhas = new ArrayList<>();

        for (Orcamento orcamento : orcamentos) {
            linhas.add(orcamento.gerarLinhaArquivo());
        }

        escreverCsv(caminhoOrcamentosCsv, CABECALHO_ORCAMENTOS, linhas);
    }

    public void reescreverRetornos(ArrayList<Retorno> retornos) {
        ArrayList<String> linhas = new ArrayList<>();

        for (Retorno retorno : retornos) {
            linhas.add(retorno.gerarLinhaArquivo());
        }

        escreverCsv(caminhoRetornosCsv, CABECALHO_RETORNOS, linhas);
    }

    private void reescreverClientes(ArrayList<Cliente> clientes) {
        ArrayList<String> linhas = new ArrayList<>();

        for (Cliente cliente : clientes) {
            linhas.add(cliente.gerarLinhaArquivo());
        }

        escreverCsv(caminhoClientesCsv, CABECALHO_CLIENTES, linhas);
    }

    private void reescreverProfissionais(
            ArrayList<Profissional> profissionais) {
        ArrayList<String> linhas = new ArrayList<>();

        for (Profissional profissional : profissionais) {
            linhas.add(profissional.gerarLinhaArquivo());
        }

        escreverCsv(caminhoProfissionaisCsv, CABECALHO_PROFISSIONAIS, linhas);
    }

    private void reescreverProcedimentos(
            ArrayList<Procedimento> procedimentos) {
        ArrayList<String> tatuagens = new ArrayList<>();
        ArrayList<String> piercings = new ArrayList<>();
        ArrayList<String> retoques = new ArrayList<>();

        for (Procedimento procedimento : procedimentos) {
            if (procedimento instanceof Tatuagem) {
                tatuagens.add(procedimento.gerarLinhaArquivo());
            } else if (procedimento instanceof Piercing) {
                piercings.add(procedimento.gerarLinhaArquivo());
            } else if (procedimento instanceof Retoque) {
                retoques.add(procedimento.gerarLinhaArquivo());
            }
        }

        escreverCsv(caminhoTatuagemCsv, CABECALHO_TATUAGENS, tatuagens);
        escreverCsv(caminhoPiercingCsv, CABECALHO_PIERCINGS, piercings);
        escreverCsv(caminhoRetoqueCsv, CABECALHO_RETOQUES, retoques);
    }

    private void reescreverSessoes(ArrayList<Sessao> sessoes) {
        ArrayList<String> linhasSessoes = new ArrayList<>();
        ArrayList<String> linhasItens = new ArrayList<>();

        for (Sessao sessao : sessoes) {
            linhasSessoes.add(sessao.gerarLinhaArquivo());

            for (ItemSessao item : sessao.getItens()) {
                linhasItens.add(item.gerarLinhaArquivo(sessao.getId()));
            }
        }

        escreverCsv(caminhoSessoesCsv, CABECALHO_SESSOES, linhasSessoes);
        escreverCsv(caminhoItensSessaoCsv, CABECALHO_ITENS_SESSAO, linhasItens);
    }

    private void reescreverItensOrcamento(ArrayList<Orcamento> orcamentos) {
        ArrayList<String> linhas = new ArrayList<>();

        for (Orcamento orcamento : orcamentos) {
            for (ItemOrcamento item : orcamento.getItens()) {
                linhas.add(item.gerarLinhaArquivo(orcamento.getId()));
            }
        }

        escreverCsv(
                caminhoItensOrcamentoCsv,
                CABECALHO_ITENS_ORCAMENTO,
                linhas);
    }

    private void carregarClientes(ArrayList<Cliente> clientes) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoClientesCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 6) {
                    System.out.println("Linha inválida em clientes.csv: " + linha);
                    continue;
                }

                if (buscarClientePorId(clientes, partes[0]) != null) {
                    System.out.println(
                            "Cliente duplicado em clientes.csv: " + linha);
                    continue;
                }

                Cliente cliente = new Cliente(
                        partes[0], partes[1], partes[2], partes[3], partes[4],
                        LocalDate.parse(partes[5]));
                clientes.add(cliente);
            } catch (DateTimeParseException | IllegalArgumentException e) {
                System.out.println("Dados inválidos em clientes.csv: " + linha);
            }
        }
    }

    private void carregarProfissionais(ArrayList<Profissional> profissionais) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoProfissionaisCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 7) {
                    System.out.println(
                            "Linha inválida em profissionais.csv: " + linha);
                    continue;
                }

                if (buscarProfissionalPorId(profissionais, partes[0]) != null) {
                    System.out.println(
                            "Profissional duplicado em profissionais.csv: "
                            + linha);
                    continue;
                }

                double percentualComissao = Double.parseDouble(partes[6]);
                Profissional profissional = new Profissional(
                        partes[0], partes[1], partes[2], partes[3], partes[4],
                        partes[5], percentualComissao);
                profissionais.add(profissional);
            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Dados inválidos em profissionais.csv: " + linha);
            }
        }
    }

    private void carregarTatuagens(ArrayList<Procedimento> procedimentos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoTatuagemCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 9) {
                    System.out.println("Linha inválida em tatuagem.csv: " + linha);
                    continue;
                }

                if (buscarProcedimentoPorId(procedimentos, partes[0]) != null) {
                    System.out.println(
                            "Procedimento duplicado em tatuagem.csv: " + linha);
                    continue;
                }

                if (!partes[8].equalsIgnoreCase("true")
                        && !partes[8].equalsIgnoreCase("false")) {
                    System.out.println(
                            "Valor inválido para Colorida em tatuagem.csv: "
                            + linha);
                    continue;
                }

                double valorBase = Double.parseDouble(partes[3]);
                Duration duracaoEstimada
                        = Duration.ofMinutes(Long.parseLong(partes[4]));
                boolean colorida = Boolean.parseBoolean(partes[8]);
                Tatuagem tatuagem = new Tatuagem(
                        partes[0], partes[2], valorBase, duracaoEstimada,
                        Double.parseDouble(partes[7]), colorida);
                procedimentos.add(tatuagem);
            } catch (IllegalArgumentException e) {
                System.out.println("Dados inválidos em tatuagem.csv: " + linha);
            }
        }
    }

    private void carregarPiercings(ArrayList<Procedimento> procedimentos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoPiercingCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 8) {
                    System.out.println("Linha inválida em piercing.csv: " + linha);
                    continue;
                }

                if (buscarProcedimentoPorId(procedimentos, partes[0]) != null) {
                    System.out.println(
                            "Procedimento duplicado em piercing.csv: " + linha);
                    continue;
                }

                double valorBase = Double.parseDouble(partes[3]);
                Duration duracaoEstimada
                        = Duration.ofMinutes(Long.parseLong(partes[4]));
                double valorJoia = Double.parseDouble(partes[7]);
                Piercing piercing = new Piercing(
                        partes[0], partes[2], valorBase, duracaoEstimada,
                        valorJoia);
                procedimentos.add(piercing);
            } catch (IllegalArgumentException e) {
                System.out.println("Dados inválidos em piercing.csv: " + linha);
            }
        }
    }

    private void carregarRetoques(ArrayList<Procedimento> procedimentos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoRetoqueCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 8) {
                    System.out.println("Linha inválida em retoque.csv: " + linha);
                    continue;
                }

                if (buscarProcedimentoPorId(procedimentos, partes[0]) != null) {
                    System.out.println(
                            "Procedimento duplicado em retoque.csv: " + linha);
                    continue;
                }

                double valorBase = Double.parseDouble(partes[3]);
                Duration duracaoEstimada
                        = Duration.ofMinutes(Long.parseLong(partes[4]));
                Retoque retoque = new Retoque(
                        partes[0], partes[2], valorBase, duracaoEstimada,
                        partes[7]);
                procedimentos.add(retoque);
            } catch (IllegalArgumentException e) {
                System.out.println("Dados inválidos em retoque.csv: " + linha);
            }
        }
    }

    private void carregarAgendamentos(
            ArrayList<Cliente> clientes,
            ArrayList<Profissional> profissionais,
            ArrayList<Agendamento> agendamentos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoAgendamentosCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 7) {
                    System.out.println(
                            "Linha inválida em agendamentos.csv: " + linha);
                    continue;
                }

                if (buscarAgendamentoPorId(agendamentos, partes[0]) != null) {
                    System.out.println(
                            "Agendamento duplicado em agendamentos.csv: "
                            + linha);
                    continue;
                }

                Cliente cliente = buscarClientePorId(clientes, partes[1]);
                Profissional profissional
                        = buscarProfissionalPorId(profissionais, partes[2]);

                if (cliente == null || profissional == null) {
                    System.out.println(
                            "Cliente ou profissional não encontrado em "
                            + "agendamentos.csv: " + linha);
                    continue;
                }

                LocalDateTime inicio = LocalDateTime.parse(partes[3]);
                Duration duracao = Duration.parse(partes[4]);
                double valorCombinado = Double.parseDouble(partes[5]);
                StatusAgendamento status
                        = StatusAgendamento.valueOf(partes[6]);
                Agendamento agendamento = new Agendamento(
                        partes[0], cliente, profissional, inicio, duracao,
                        valorCombinado, status);
                agendamentos.add(agendamento);

                if (status == StatusAgendamento.AGENDADO) {
                    adicionarNaAgenda(
                            profissional.getAgenda(), agendamento);
                }
            } catch (DateTimeParseException | IllegalArgumentException e) {
                System.out.println(
                        "Dados inválidos em agendamentos.csv: " + linha);
            }
        }
    }

    private void carregarSessoes(
            ArrayList<Agendamento> agendamentos,
            ArrayList<Sessao> sessoes) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoSessoesCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 6) {
                    System.out.println("Linha inválida em sessoes.csv: " + linha);
                    continue;
                }

                if (buscarSessaoPorId(sessoes, partes[0]) != null) {
                    System.out.println(
                            "Sessão duplicada em sessoes.csv: " + linha);
                    continue;
                }

                Agendamento agendamento
                        = buscarAgendamentoPorId(agendamentos, partes[1]);

                if (agendamento == null) {
                    System.out.println(
                            "Agendamento não encontrado em sessoes.csv: "
                            + linha);
                    continue;
                }

                LocalDateTime realizadoEm = LocalDateTime.parse(partes[2]);
                double valorMateriais = Double.parseDouble(partes[3]);
                double descontoPercentual = Double.parseDouble(partes[4]);
                Sessao sessao = new Sessao(
                        partes[0], agendamento, realizadoEm, valorMateriais,
                        descontoPercentual, partes[5]);
                sessoes.add(sessao);
            } catch (DateTimeParseException | IllegalArgumentException e) {
                System.out.println("Dados inválidos em sessoes.csv: " + linha);
            }
        }
    }

    private void carregarItensSessao(
            ArrayList<Sessao> sessoes,
            ArrayList<Procedimento> procedimentos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoItensSessaoCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 5) {
                    System.out.println(
                            "Linha inválida em itens_sessao.csv: " + linha);
                    continue;
                }

                Sessao sessao = buscarSessaoPorId(sessoes, partes[1]);

                if (sessao == null) {
                    System.out.println(
                            "Sessão não encontrada em itens_sessao.csv: "
                            + linha);
                    continue;
                }

                if (existeItemSessao(sessao, partes[0])) {
                    System.out.println(
                            "Item duplicado em itens_sessao.csv: " + linha);
                    continue;
                }

                Procedimento procedimento
                        = buscarProcedimentoPorId(procedimentos, partes[2]);

                if (procedimento == null) {
                    System.out.println(
                            "Procedimento não encontrado em itens_sessao.csv: "
                            + linha);
                    continue;
                }

                ItemSessao item = new ItemSessao(
                        partes[0], procedimento, Integer.parseInt(partes[3]),
                        Double.parseDouble(partes[4]));
                sessao.adicionarItem(item);
            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Dados inválidos em itens_sessao.csv: " + linha);
            }
        }
    }

    private void carregarRetornos(
            ArrayList<Sessao> sessoes,
            ArrayList<Retorno> retornos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoRetornosCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 5) {
                    System.out.println("Linha inválida em retornos.csv: " + linha);
                    continue;
                }

                if (buscarRetornoPorId(retornos, partes[0]) != null) {
                    System.out.println(
                            "Retorno duplicado em retornos.csv: " + linha);
                    continue;
                }

                Sessao sessao = buscarSessaoPorId(sessoes, partes[1]);

                if (sessao == null) {
                    System.out.println(
                            "Sessão não encontrada em retornos.csv: " + linha);
                    continue;
                }

                LocalDateTime inicio = LocalDateTime.parse(partes[2]);
                Duration duracao = Duration.parse(partes[3]);
                StatusAgendamento status
                        = StatusAgendamento.valueOf(partes[4]);
                Retorno retorno = new Retorno(
                        partes[0], sessao, inicio, duracao, status);
                retornos.add(retorno);

                if (status == StatusAgendamento.AGENDADO) {
                    Profissional profissional = sessao.getAgendamento()
                            .getProfissional();
                    adicionarNaAgenda(profissional.getAgenda(), retorno);
                }
            } catch (DateTimeParseException | IllegalArgumentException e) {
                System.out.println("Dados inválidos em retornos.csv: " + linha);
            }
        }
    }

    private void carregarOrcamentos(
            ArrayList<Cliente> clientes,
            ArrayList<Orcamento> orcamentos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoOrcamentosCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 6) {
                    System.out.println(
                            "Linha inválida em orcamentos.csv: " + linha);
                    continue;
                }

                if (buscarOrcamentoPorId(orcamentos, partes[0]) != null) {
                    System.out.println(
                            "Orçamento duplicado em orcamentos.csv: " + linha);
                    continue;
                }

                Cliente cliente = buscarClientePorId(clientes, partes[1]);

                if (cliente == null) {
                    System.out.println(
                            "Cliente não encontrado em orcamentos.csv: "
                            + linha);
                    continue;
                }

                LocalDate criadoEm = LocalDate.parse(partes[2]);
                LocalDate validade = LocalDate.parse(partes[3]);
                double descontoPercentual = Double.parseDouble(partes[4]);
                StatusOrcamento status
                        = StatusOrcamento.valueOf(partes[5]);
                Orcamento orcamento = new Orcamento(
                        partes[0], cliente, criadoEm, validade,
                        descontoPercentual, status);
                orcamentos.add(orcamento);
            } catch (DateTimeParseException | IllegalArgumentException e) {
                System.out.println("Dados inválidos em orcamentos.csv: " + linha);
            }
        }
    }

    private void carregarItensOrcamento(
            ArrayList<Orcamento> orcamentos,
            ArrayList<Procedimento> procedimentos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoItensOrcamentoCsv);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 5) {
                    System.out.println(
                            "Linha inválida em itens_orcamento.csv: " + linha);
                    continue;
                }

                Orcamento orcamento
                        = buscarOrcamentoPorId(orcamentos, partes[1]);

                if (orcamento == null) {
                    System.out.println(
                            "Orçamento não encontrado em itens_orcamento.csv: "
                            + linha);
                    continue;
                }

                if (existeItemOrcamento(orcamento, partes[0])) {
                    System.out.println(
                            "Item duplicado em itens_orcamento.csv: " + linha);
                    continue;
                }

                Procedimento procedimento
                        = buscarProcedimentoPorId(procedimentos, partes[2]);

                if (procedimento == null) {
                    System.out.println(
                            "Procedimento não encontrado em "
                            + "itens_orcamento.csv: " + linha);
                    continue;
                }

                ItemOrcamento item = new ItemOrcamento(
                        partes[0], procedimento, Integer.parseInt(partes[3]),
                        Double.parseDouble(partes[4]));
                orcamento.adicionarItemCarregado(item);
            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Dados inválidos em itens_orcamento.csv: " + linha);
            }
        }
    }

    private void adicionarNaAgenda(Agenda agenda, Agendavel agendavel) {
        try {
            agenda.adicionar(agendavel);
        } catch (ConflitoHorarioException e) {
            System.out.println("Conflito de horário ao reconstruir a agenda: "
                    + e.getMessage());
        }
    }

    private Cliente buscarClientePorId(
            ArrayList<Cliente> clientes, String id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId().equals(id)) {
                return cliente;
            }
        }

        return null;
    }

    private Profissional buscarProfissionalPorId(
            ArrayList<Profissional> profissionais, String id) {
        for (Profissional profissional : profissionais) {
            if (profissional.getId().equals(id)) {
                return profissional;
            }
        }

        return null;
    }

    private Procedimento buscarProcedimentoPorId(
            ArrayList<Procedimento> procedimentos, String id) {
        for (Procedimento procedimento : procedimentos) {
            if (procedimento.getId().equals(id)) {
                return procedimento;
            }
        }

        return null;
    }

    private Agendamento buscarAgendamentoPorId(
            ArrayList<Agendamento> agendamentos, String id) {
        for (Agendamento agendamento : agendamentos) {
            if (agendamento.getId().equals(id)) {
                return agendamento;
            }
        }

        return null;
    }

    private Sessao buscarSessaoPorId(ArrayList<Sessao> sessoes, String id) {
        for (Sessao sessao : sessoes) {
            if (sessao.getId().equals(id)) {
                return sessao;
            }
        }

        return null;
    }

    private Orcamento buscarOrcamentoPorId(
            ArrayList<Orcamento> orcamentos, String id) {
        for (Orcamento orcamento : orcamentos) {
            if (orcamento.getId().equals(id)) {
                return orcamento;
            }
        }

        return null;
    }

    private Retorno buscarRetornoPorId(
            ArrayList<Retorno> retornos, String id) {
        for (Retorno retorno : retornos) {
            if (retorno.getId().equals(id)) {
                return retorno;
            }
        }

        return null;
    }

    private boolean existeItemSessao(Sessao sessao, String id) {
        for (ItemSessao item : sessao.getItens()) {
            if (item.getId().equals(id)) {
                return true;
            }
        }

        return false;
    }

    private boolean existeItemOrcamento(Orcamento orcamento, String id) {
        for (ItemOrcamento item : orcamento.getItens()) {
            if (item.getId().equals(id)) {
                return true;
            }
        }

        return false;
    }

    private ArrayList<String> lerLinhasCsv(Path caminho) {
        ArrayList<String> linhas = new ArrayList<>();

        try {
            linhas.addAll(Files.readAllLines(caminho, StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.out.println("Erro ao carregar " + caminho + ": "
                    + e.getMessage());
        }

        return linhas;
    }

    private void criarArquivoCsvSeNecessario(Path caminho, String cabecalho) {
        try {
            Files.createDirectories(caminho.getParent());
            if (!Files.exists(caminho) || Files.size(caminho) == 0) {
                Files.writeString(
                        caminho,
                        cabecalho + System.lineSeparator(),
                        StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING
                );
            }
        } catch (IOException e) {
            System.out.println("Erro ao criar " + caminho + ": "
                    + e.getMessage());
        }
    }

    private void anexarLinhaCsv(Path caminho, String linha) {
        try {
            Files.createDirectories(caminho.getParent());
            Files.writeString(
                    caminho,
                    linha + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            System.out.println("Erro ao salvar " + caminho + ": "
                    + e.getMessage());
        }
    }

    private void escreverCsv(
            Path caminho, String cabecalho, ArrayList<String> linhas) {
        ArrayList<String> conteudo = new ArrayList<>();
        conteudo.add(cabecalho);
        conteudo.addAll(linhas);

        try {
            Files.createDirectories(caminho.getParent());
            Files.write(caminho, conteudo, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Erro ao salvar " + caminho + ": "
                    + e.getMessage());
        }
    }
}
