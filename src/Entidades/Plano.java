package Entidades;

public class Plano {
	
	private TipoPlano tipo;
	private Integer duracao;
	private static final Double TAXA_MATRICULA = 50.0;
	
	

	public Plano(TipoPlano tipo, Integer duracao) {
		this.tipo = tipo;
		this.duracao = duracao;
	}

	public TipoPlano getTipo() {
		return tipo;
	}


	public Integer getDuracao() {
		return duracao;
	}


	public Double getValorMensal() {
		return tipo.getValorMensal();
	}
	

	private Double calculoPorcentagemDesconto(){
		
		switch(duracao) {
		case 1:
			return 0.0;
		case 3:
			return 0.05;
		case 6:
			return 0.10;
		case 12:
			return 0.15;
		default:
			throw new IllegalArgumentException("A duração é inválida");
		}
	}
	
	public Double calculaValorTotal() {
		Double mensalidades = getValorMensal() * duracao;
		Double comDesconto = mensalidades * (1 - calculoPorcentagemDesconto());
		return comDesconto + TAXA_MATRICULA;
		
	}


	@Override
	public String toString() {
		return tipo + "";
	}
	
	
}
