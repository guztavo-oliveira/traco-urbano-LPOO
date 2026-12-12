package tracoUrbanoLPOO;

import java.time.Duration;
import java.util.UUID;

public class Retoque extends Procedimento {
    private String descricao;

    public Retoque(String nome, double valorBase, Duration duracaoEstimada,
            String descricao) {
        this(UUID.randomUUID().toString(), nome, valorBase, duracaoEstimada,
                descricao);
    }

    public Retoque(String id, String nome, double valorBase,
            Duration duracaoEstimada, String descricao) {
        super(id, nome, valorBase, duracaoEstimada);
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição do retoque é obrigatória.");
        }

        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public double calcularValor() {
        return getValorBase();
    }

    @Override
    public int getDiasParaRetorno() {
        return 30;
    }

    @Override
    public String getTipo() {
        return "Retoque";
    }

	@Override
	public String gerarLinhaArquivo() {
		return super.gerarLinhaArquivo() + ";" + descricao;
	}
}
