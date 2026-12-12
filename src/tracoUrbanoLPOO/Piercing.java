package tracoUrbanoLPOO;

import java.time.Duration;
import java.util.UUID;

public class Piercing extends Procedimento {
    private double valorJoia;

    public Piercing(String nome, double valorBase, Duration duracaoEstimada,
            double valorJoia) {
        this(UUID.randomUUID().toString(), nome, valorBase, duracaoEstimada,
                valorJoia);
    }

    public Piercing(String id, String nome, double valorBase,
            Duration duracaoEstimada, double valorJoia) {
        super(id, nome, valorBase, duracaoEstimada);
        if (valorJoia < 0) {
            throw new IllegalArgumentException("O valor da joia não pode ser negativo.");
        }

        this.valorJoia = valorJoia;
    }

    public double getValorJoia() {
        return valorJoia;
    }

    @Override
    public double calcularValor() {
        return getValorBase() + valorJoia;
    }

    @Override
    public int getDiasParaRetorno() {
        return 30;
    }

    @Override
    public String getTipo() {
        return "Piercing";
    }

	@Override
	public String gerarLinhaArquivo() {
		return super.gerarLinhaArquivo() + ";" + valorJoia;
	}
}
