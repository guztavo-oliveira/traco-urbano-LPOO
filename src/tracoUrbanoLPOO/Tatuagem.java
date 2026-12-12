package tracoUrbanoLPOO;

import java.time.Duration;
import java.util.UUID;

public class Tatuagem extends Procedimento {
    private double tamanhoCm;
    private boolean colorida;

    public Tatuagem(String nome, double valorBase, Duration duracaoEstimada,
            boolean colorida) {
        this(UUID.randomUUID().toString(), nome, valorBase, duracaoEstimada, 0,
                colorida);
    }

    public Tatuagem(String nome, double valorBase, Duration duracaoEstimada,
            double tamanhoCm, boolean colorida) {
        this(UUID.randomUUID().toString(), nome, valorBase, duracaoEstimada,
                tamanhoCm, colorida);
    }

    public Tatuagem(String id, String nome, double valorBase,
            Duration duracaoEstimada, double tamanhoCm, boolean colorida) {
        super(id, nome, valorBase, duracaoEstimada);
        if (tamanhoCm < 0) {
            throw new IllegalArgumentException("O tamanho não pode ser negativo.");
        }

        this.tamanhoCm = tamanhoCm;
        this.colorida = colorida;
    }

    public double getTamanhoCm() {
        return tamanhoCm;
    }

    public boolean isColorida() {
        return colorida;
    }

    @Override
    public double calcularValor() {
        if (colorida) {
            return getValorBase() * 1.30;
        }

        return getValorBase();
    }

    @Override
    public int getDiasParaRetorno() {
        return 30;
    }

    @Override
    public String getTipo() {
        return "Tatuagem";
    }

	@Override
	public String gerarLinhaArquivo() {
		return super.gerarLinhaArquivo() + ";" + tamanhoCm + ";" + colorida;
	}
}
