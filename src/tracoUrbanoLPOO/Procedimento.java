package tracoUrbanoLPOO;

import java.time.Duration;

public abstract class Procedimento {
	private String id;
	private String nome;
	private double valorBase;
	private Duration duracaoEstimada;
	
	public Procedimento(String id, String nome, double valorBase, Duration duracaoEstimada) {
		if (id == null || id.isBlank() || nome == null || nome.isBlank()
			|| valorBase < 0 || duracaoEstimada == null || duracaoEstimada.isNegative() || duracaoEstimada.isZero()) {
			throw new IllegalArgumentException("Dados do procedimento inválidos.");
		}

		this.id = id;
		this.nome = nome;
		this.valorBase = valorBase;
		this.duracaoEstimada = duracaoEstimada;
	}
			
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public double getValorBase() {
		return valorBase;
	}

	public void setValorBase(double valorBase) { //TODO remover
		if (valorBase < 0) {
			throw new IllegalArgumentException("O valor base não pode ser negativo.");
		}

		this.valorBase = valorBase;
	}

	public Duration getDuracaoEstimada() {
		return duracaoEstimada;
	}

	public void setDuracaoEstimada(Duration duracaoEstimada) {//TODO remover
		if (duracaoEstimada == null || duracaoEstimada.isNegative()
				|| duracaoEstimada.isZero()) {
			throw new IllegalArgumentException("A duração estimada deve ser positiva.");
		}

		this.duracaoEstimada = duracaoEstimada;
	}

	public String gerarLinhaArquivo() {
		return id + ";" + getTipo() + ";" + nome + ";" + valorBase + ";"+  duracaoEstimada.toMinutes() + ";" + calcularValor() + ";" + getDiasParaRetorno();
	}

	public abstract double calcularValor();
	
	public abstract int getDiasParaRetorno();
	
	public abstract String getTipo();
	
}
