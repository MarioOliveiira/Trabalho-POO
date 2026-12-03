package Entidades;

public class Aluno extends Pessoa implements Pagavel {

	private Double peso;
	private Plano plano;
	private Instrutor instrutor;

	public Aluno(String nome, String sobrenome, Integer idade, String cpf, Double peso, Plano plano) {
		super(nome, sobrenome, idade, cpf);
		this.peso = peso;
		this.plano = plano;
	}

	public Instrutor getInstrutor() {
		return instrutor;
	}

	public void setInstrutor(Instrutor instrutor) {
		this.instrutor = instrutor;
	}

	public Plano getPlano() {
		return plano;
	}

	public void setPlano(Plano plano) {
		this.plano = plano;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	@Override
	public String toString() {
		return super.toString() + "Peso: " + peso + " Plano: " + plano;
	}

	@Override
	public Double calculaValorTotal() {
		return plano.calculaValorTotal();
	}

}
