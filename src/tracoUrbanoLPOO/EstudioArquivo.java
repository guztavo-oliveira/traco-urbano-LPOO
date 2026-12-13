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
    private Path caminhoClientesCsv;
    private Path caminhoClientesTxt;
    private Path caminhoProfissionaisCsv;
    private Path caminhoProfissionaisTxt;
    private Path caminhoTatuagemCsv;
    private Path caminhoTatuagemTxt;
    private Path caminhoPiercingCsv;
    private Path caminhoPiercingTxt;
    private Path caminhoRetoqueCsv;
    private Path caminhoRetoqueTxt;
    private Path caminhoAgendamentosCsv;
    private Path caminhoAgendamentosTxt;

    public EstudioArquivo() {
        caminhoClientesCsv = Path.of("dados", "clientes.csv");
        caminhoClientesTxt = Path.of("dados", "clientes.txt");
        caminhoProfissionaisCsv = Path.of("dados", "profissionais.csv");
        caminhoProfissionaisTxt = Path.of("dados", "profissionais.txt");
        caminhoTatuagemCsv = Path.of("dados", "tatuagem.csv");
        caminhoTatuagemTxt = Path.of("dados", "tatuagem.txt");
        caminhoPiercingCsv = Path.of("dados", "piercing.csv");
        caminhoPiercingTxt = Path.of("dados", "piercing.txt");
        caminhoRetoqueCsv = Path.of("dados", "retoque.csv");
        caminhoRetoqueTxt = Path.of("dados", "retoque.txt");
        caminhoAgendamentosCsv = Path.of("dados", "agendamentos.csv");
        caminhoAgendamentosTxt = Path.of("dados", "agendamentos.txt");

        criarArquivoCsvSeNecessario(
                caminhoClientesCsv, "ID;Nome;CPF;Telefone;Email;Data de Nascimento");
        criarArquivoCsvSeNecessario(
                caminhoProfissionaisCsv,
                "ID;Nome;CPF;Telefone;Email;Especialidade;Percentual de Comissão");
        criarArquivoCsvSeNecessario(
                caminhoTatuagemCsv,
                "ID;Tipo;Nome;Valor Base;Duração Estimada;Valor Calculado;"
                        + "Dias para Retorno;Tamanho (cm);Colorida");
        criarArquivoCsvSeNecessario(
                caminhoPiercingCsv,
                "ID;Tipo;Nome;Valor Base;Duração Estimada;Valor Calculado;"
                        + "Dias para Retorno;Valor da Joia");
        criarArquivoCsvSeNecessario(
                caminhoRetoqueCsv,
                "ID;Tipo;Nome;Valor Base;Duração Estimada;Valor Calculado;"
                        + "Dias para Retorno;Descrição");
        criarArquivoCsvSeNecessario(
                caminhoAgendamentosCsv,
                "ID;Cliente ID;Profissional ID;Início;Duração;Valor Combinado;Status");
    }

    public void carregarDados(
            ArrayList<Cliente> clientes,
            ArrayList<Profissional> profissionais,
            ArrayList<Procedimento> procedimentos,
            ArrayList<Agendamento> agendamentos) {
        carregarClientes(clientes);
        carregarProfissionais(profissionais);
        carregarTatuagens(procedimentos);
        carregarPiercings(procedimentos);
        carregarRetoques(procedimentos);
        carregarAgendamentos(clientes, profissionais, agendamentos);
    }

    public void salvarCliente(Cliente cliente) {
        salvarCsv(caminhoClientesCsv, cliente.gerarLinhaArquivo());
        salvarArquivo(caminhoClientesTxt, cliente.toString());
    }

    public void salvarProfissional(Profissional profissional) {
        salvarCsv(caminhoProfissionaisCsv, profissional.gerarLinhaArquivo());
        String linhaTxt = "ID: " + profissional.getId()
                + " | Nome: " + profissional.getNome()
                + " | CPF: " + profissional.getCpf()
                + " | Telefone: " + profissional.getTelefone()
                + " | Email: " + profissional.getEmail()
                + " | Especialidade: " + profissional.getEspecialidade()
                + " | Comissão: " + profissional.getPercentualComissao() + "%";
        salvarArquivo(caminhoProfissionaisTxt, linhaTxt);
    }

    public void salvarProcedimento(Procedimento procedimento) {
        if (procedimento instanceof Tatuagem) {
            salvarCsv(caminhoTatuagemCsv, procedimento.gerarLinhaArquivo());
            Tatuagem tatuagem = (Tatuagem) procedimento;
            String linhaTxt = gerarTextoProcedimento(tatuagem)
                    + " | Tamanho: " + tatuagem.getTamanhoCm() + " cm"
                    + " | Colorida: " + (tatuagem.isColorida() ? "Sim" : "Não");
            salvarArquivo(caminhoTatuagemTxt, linhaTxt);
        } else if (procedimento instanceof Piercing) {
            salvarCsv(caminhoPiercingCsv, procedimento.gerarLinhaArquivo());
            Piercing piercing = (Piercing) procedimento;
            String linhaTxt = gerarTextoProcedimento(piercing)
                    + " | Valor da joia: R$ " + piercing.getValorJoia();
            salvarArquivo(caminhoPiercingTxt, linhaTxt);
        } else if (procedimento instanceof Retoque) {
            salvarCsv(caminhoRetoqueCsv, procedimento.gerarLinhaArquivo());
            Retoque retoque = (Retoque) procedimento;
            String linhaTxt = gerarTextoProcedimento(retoque)
                    + " | Descrição: " + retoque.getDescricao();
            salvarArquivo(caminhoRetoqueTxt, linhaTxt);
        } else {
            System.out.println("Tipo de procedimento sem arquivo CSV configurado: "
                    + procedimento.getTipo());
        }
    }

    private String gerarTextoProcedimento(Procedimento procedimento) {
        return procedimento.getTipo()
                + " | ID: " + procedimento.getId()
                + " | Nome: " + procedimento.getNome()
                + " | Valor base: R$ " + procedimento.getValorBase()
                + " | Duração estimada: " + procedimento.getDuracaoEstimada()
                + " | Valor calculado: R$ " + procedimento.calcularValor()
                + " | Dias para retorno: " + procedimento.getDiasParaRetorno();
    }

    public void salvarAgendamento(Agendamento agendamento) {
        salvarCsv(caminhoAgendamentosCsv, agendamento.gerarLinhaArquivo());
        String linhaTxt = "Agendamento | ID: " + agendamento.getId()
                + " | Início: " + agendamento.getInicio()
                + " | Duração: " + agendamento.getDuracao()
                + " | Valor combinado: R$ " + agendamento.getValorCombinado()
                + " | Status: " + agendamento.getStatus().getDescricao();
        salvarArquivo(caminhoAgendamentosTxt, linhaTxt);
    }

    private void carregarClientes(ArrayList<Cliente> clientes) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoClientesCsv);
        for (int indice = 1; indice < linhas.size(); indice++) {
            String linha = linhas.get(indice);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 6) {
                    System.out.println("Linha inválida em clientes.csv: " + linha);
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
        for (int indice = 1; indice < linhas.size(); indice++) {
            String linha = linhas.get(indice);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 7) {
                    System.out.println("Linha inválida em profissionais.csv: " + linha);
                    continue;
                }

                double percentualComissao = Double.parseDouble(partes[6]);
                Profissional profissional = new Profissional(
                        partes[0], partes[1], partes[2], partes[3], partes[4],
                        partes[5], percentualComissao);
                profissionais.add(profissional);
            } catch (IllegalArgumentException e) {
                System.out.println("Dados inválidos em profissionais.csv: " + linha);
            }
        }
    }

    private void carregarTatuagens(ArrayList<Procedimento> procedimentos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoTatuagemCsv);
        for (int indice = 1; indice < linhas.size(); indice++) {
            String linha = linhas.get(indice);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 9) {
                    System.out.println("Linha inválida em tatuagem.csv: " + linha);
                    continue;
                }

                if (!partes[8].equalsIgnoreCase("true")
                        && !partes[8].equalsIgnoreCase("false")) {
                    System.out.println("Valor inválido para Colorida em tatuagem.csv: " + linha);
                    continue;
                }

                double valorBase = Double.parseDouble(partes[3]);
                Duration duracaoEstimada = Duration.ofMinutes(Long.parseLong(partes[4]));
                boolean colorida = Boolean.parseBoolean(partes[8]);
                Tatuagem tatuagem = new Tatuagem(
                        partes[0], partes[2], valorBase, duracaoEstimada, Double.parseDouble(partes[7]), colorida);
                procedimentos.add(tatuagem);
            } catch (IllegalArgumentException e) {
                System.out.println("Dados inválidos em tatuagem.csv: " + linha);
            }
        }
    }

    private void carregarPiercings(ArrayList<Procedimento> procedimentos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoPiercingCsv);
        for (int indice = 1; indice < linhas.size(); indice++) {
            String linha = linhas.get(indice);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 8) {
                    System.out.println("Linha inválida em piercing.csv: " + linha);
                    continue;
                }

                double valorBase = Double.parseDouble(partes[3]);
                Duration duracaoEstimada = Duration.ofMinutes(Long.parseLong(partes[4]));
                double valorJoia = Double.parseDouble(partes[7]);
                Piercing piercing = new Piercing(
                        partes[0], partes[2], valorBase, duracaoEstimada, valorJoia);
                procedimentos.add(piercing);
            } catch (IllegalArgumentException e) {
                System.out.println("Dados inválidos em piercing.csv: " + linha);
            }
        }
    }

    private void carregarRetoques(ArrayList<Procedimento> procedimentos) {
        ArrayList<String> linhas = lerLinhasCsv(caminhoRetoqueCsv);
        for (int indice = 1; indice < linhas.size(); indice++) {
            String linha = linhas.get(indice);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 8) {
                    System.out.println("Linha inválida em retoque.csv: " + linha);
                    continue;
                }

                double valorBase = Double.parseDouble(partes[3]);
                Duration duracaoEstimada = Duration.ofMinutes(Long.parseLong(partes[4]));
                Retoque retoque = new Retoque(
                        partes[0], partes[2], valorBase, duracaoEstimada, partes[7]);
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
        for (int indice = 1; indice < linhas.size(); indice++) {
            String linha = linhas.get(indice);
            String[] partes = linha.split(";", -1);

            try {
                if (partes.length != 7 && partes.length != 5) {
                    System.out.println("Linha inválida em agendamentos.csv: " + linha);
                    continue;
                }

                String id = partes[0];
                Cliente cliente = null;
                Profissional profissional = null;
                int indiceInicio = 1;

                if (partes.length == 7) {
                    cliente = buscarClientePorId(clientes, partes[1]);
                    profissional = buscarProfissionalPorId(profissionais, partes[2]);

                    if ((!partes[1].isEmpty() && cliente == null)
                            || (!partes[2].isEmpty() && profissional == null)) {
                        System.out.println("Cliente ou profissional não encontrado em agendamentos.csv: "
                                + linha);
                        continue;
                    }

                    indiceInicio = 3;
                }

                LocalDateTime inicio = LocalDateTime.parse(partes[indiceInicio]);
                Duration duracao = Duration.parse(partes[indiceInicio + 1]);
                double valorCombinado = Double.parseDouble(partes[indiceInicio + 2]);
                StatusAgendamento status = StatusAgendamento.valueOf(partes[indiceInicio + 3]);
                agendamentos.add(new Agendamento(
                        id, cliente, profissional, inicio, duracao, valorCombinado, status));
            } catch (DateTimeParseException | IllegalArgumentException e) {
                System.out.println("Dados inválidos em agendamentos.csv: " + linha);
            }
        }
    }

    private Cliente buscarClientePorId(ArrayList<Cliente> clientes, String id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId().equals(id)) {
                return cliente;
            }
        }

        return null;
    }

    private Profissional buscarProfissionalPorId(
            ArrayList<Profissional> profissionais,
            String id) {
        for (Profissional profissional : profissionais) {
            if (profissional.getId().equals(id)) {
                return profissional;
            }
        }

        return null;
    }

    private ArrayList<String> lerLinhasCsv(Path caminho) {
        ArrayList<String> linhas = new ArrayList<>();

        try {
            linhas.addAll(Files.readAllLines(caminho, StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.out.println("Erro ao carregar " + caminho + ": " + e.getMessage());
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
            System.out.println("Erro ao criar " + caminho + ": " + e.getMessage());
        }
    }

    private void salvarCsv(Path caminho, String linha) {
        salvarArquivo(caminho, linha);
    }

    private void salvarArquivo(Path caminho, String linha) {
        try {
            Files.createDirectories(caminho.getParent());
            Files.writeString(
                    caminho,
                    linha + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

            System.out.println("Novo registro salvo em " + caminho + ".");
        } catch (IOException e) {
            System.out.println("Erro ao salvar " + caminho + ": " + e.getMessage());
        }
    }
}
