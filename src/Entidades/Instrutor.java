package Entidades;

public class Instrutor extends Pessoa implements Pagavel {
	private Double salario;

	public Instrutor(String nome, String sobrenome, Integer idade, String cpf, Double salario) {
		super(nome, sobrenome, idade, cpf);
		this.salario = salario;
	}

	public Double getSalario() {
		return salario;
	}

	public void setSalario(Double salario) {
		this.salario = salario;
	}

	@Override
	public Double calculaValorTotal() {
		return salario;
	}

	@Override
	public String toString() {
		return super.toString() + " Salário: " + salario;
	}

}