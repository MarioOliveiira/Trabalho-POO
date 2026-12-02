package Entidades;

public enum TipoPlano {
	BASICO (100.00),
	PRATA (120.00),
	GOLD (150.00);

	private final double valorMensal;

	private TipoPlano(double valorMensal) {
		this.valorMensal = valorMensal;
	}
	
	public Double getValorMensal() {
		return valorMensal;
	}
	
}
